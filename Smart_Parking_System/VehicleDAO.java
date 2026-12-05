package Smart_Parking_System;

import java.sql.*;

public class VehicleDAO {
    public int findOrCreate(Connection conn, Vehicle vehicle) throws SQLException{
        String selectSql = "SELECT vehicle_id FROM vehicle WHERE reg_number = ?";
        try(PreparedStatement ps = conn.prepareStatement(selectSql)){
            ps.setString(1, vehicle.getRegNumber());
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    return rs.getInt("vehicle_id");
                }
            }
        }
        String insertSql = "INSERT INTO vehicle (reg_number, vehicle_type) VALUES(?, ?";
        try(PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, vehicle.getRegNumber());
            ps.setString(2, vehicle.getVehicleType());
            ps.executeUpdate();
            try(ResultSet Keys = ps.getGeneratedKeys()){
                if(Keys.next()){
                    return Keys.getInt(1);
                }
            }


        }
        throw new SQLException("Failed to insert vehicle");
    }
}
