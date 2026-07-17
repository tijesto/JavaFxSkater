package hr.algebra.projekt2.procedures;

import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Procedures {
    public static String getSkater(int id){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement("select * from skejter where id = ?")){
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getString("ime");
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
