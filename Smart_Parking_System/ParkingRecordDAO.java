package Smart_Parking_System;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingRecordDAO {
    public class ActiveRecord{
        public final int recordID;
        public final int slotId;

        public ActiveRecord(int recordID, int slotId, LocalDateTime entryTime, String regNumber, String vehicleType, String slotCode) {
            this.recordID = recordID;
            this.slotId = slotId;
            this.entryTime = entryTime;
            this.regNumber = regNumber;
            this.vehicleType = vehicleType;
            this.slotCode = slotCode;
        }

        public final LocalDateTime entryTime;
        public final String regNumber;
        public final String vehicleType;
        public final String slotCode;

        public boolean hasActiveRecord(Connection conn, int vehicleId) throws SQLException{
            String sql = "SELECT 1 FROM parking_record WHERE vehicle_id = ? AND status = 'ACTIVE' LIMTI 1";
            try (PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setInt(1, vehicleId);
                try (ResultSet rs = ps.executeQuery()){
                    return rs.next();
                }


            }
        }
        public void insertActiveRecord(Connection conn, int vehicleId, int slotId, LocalDateTime entryTime) throws SQLException{
            String sql = "INSERT INTO parking_record(vehicle_id, slot_id, entry_time, status)" + "VALUES(?,?,?,'ACTIVE')";
            try (PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setInt(1, vehicleId);
                ps.setInt(2, slotId);
                ps.setTimestamp(3, Timestamp.valueOf(entryTime));
                ps.executeUpdate();

            }

        }
        public ActiveRecord findActiveRecord(Connection conn, String regNumber) throws SQLException{
            String sql = "SELECT pr.record_id, slot_id, pr.entry_time, v.reg_number, v.vehicle_type, ps.slot_code" +
                    "FROM parking_record pr" +
                    "JOIN vehicle v ON pr.vehicle_id = v.vehicle_id" +
                    "JOIN parking_slot ps ON ps.slot_id = ps.slot_id" +
                    "WHERE v.reg_number = ? AND pr.status = 'ACTIVE' LIMIT 1";

            try(PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, regNumber);
                try (ResultSet rs = ps.executeQuery()){
                    if(rs.next()){
                        return new ActiveRecord(
                                rs.getInt("record_id"),
                                rs.getInt("slot_id"),
                                rs.getTimestamp("entry_time").toLocalDateTime(),
                                rs.getString("reg_number"
                                ), rs.getString("vehicle_type"), rs.getString("slot_code")
                        );

                    }


                }

            }
            return null;
        }
        public void completeRecord(Connection conn, int recordID, LocalDateTime exitTime, double amountPaid) throws SQLException{
            String sql = "UPDATE parking_record SET exit_time = ?, amount_paid = ?, status = 'COMPLETED'" +
                    "WHERE record_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setTimestamp(1, Timestamp.valueOf(exitTime));
                ps.setDouble(2, amountPaid);
                ps.setInt(3, recordID);
                ps.executeUpdate();

            }
        }
        public List<String> getCurrentlyParkedSummaries(Connection conn) throws SQLException{
            List<String> list = new ArrayList<>();
            String sql = "SELECT v.reg_number, v.vehicle_type, ps.slot_code, pr.entry_time" +
                    "FROM parking_record pr" +
                    "JOIN vehicle v ON pr.vehicle_id = v.vehicle_id" +
                    "JOIN parking_slot ps ON pr.slot_id = ps.slot_id" +
                    "WHERE pr.status = 'ACTIVE' ORDER BY pr.entry_time ASC";

            try (PreparedStatement ps = conn.prepareStatement(sql)){
                ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        list.add("-" + rs.getString("reg_number") +
                                "(" + rs.getString("vehicle_type") + ") ->" +
                                rs.getString("slot_code") +
                                "| Since: " + rs.getTimestamp("entry_time").toLocalDateTime());
                    }
                }
            return list;

        }
        public List<String> getHistoryByRegNumber(Connection conn, String regNumber) throws SQLException{
            List<String> history = new ArrayList<>();
            String sql = "SELECT ps.slot_code, pr.entry_time, pr.exit_time, pr.amount_paid, pr.status" +
                    "FROM parking_record pr" +
                    "JOIN vehicle v ON pr.vehicle_id = v.vehicle_id" +
                    "JOIN parking_slot ps ON pr.slot_id = ps.slot_id" +
                    "WHERE v.rrg_number = ? ORDER BY pr.entry_time DESC";

            try (PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, regNumber);
                try (ResultSet rs = ps.executeQuery()){
                    while(rs.next()){
                        Timestamp exitTs = rs.getTimestamp("exit_time");
                        history.add("Slot: " + rs.getString("slot_code") +
                                " | Entry: " + rs.getTimestamp("entry_time").toLocalDateTime() +
                                " | Exit: " + (exitTs != null ? exitTs.toLocalDateTime() : "ACTIVE") +
                                " | Paid: " + rs.getDouble("amount_paid") +
                                " | Status: " + rs.getString("status"));                    }

                }

            }
            return history;
        }

    }
}
