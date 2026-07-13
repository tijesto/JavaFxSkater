package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.utils.AlertUtil;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteAllRepository {
    private static final String delete =
            "delete run;" +
            "delete skejter_natjecanje;" +
            "delete skejter_brand;" +
            "delete skejter_park;" +
            "delete skejter_trik;" +
            "delete natjecanje;" +
            "delete brand_opreme;" +
            "delete skate_park;" +
            "delete trik;" +
            "delete skejter;" +
            "delete korisnik;";

    public void delete(){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(delete)){
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
