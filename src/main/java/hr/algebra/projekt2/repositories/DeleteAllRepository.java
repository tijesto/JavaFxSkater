package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.utils.AlertUtil;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.io.IOException;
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
            "delete korisnik;" +
            "ALTER TABLE run ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE natjecanje ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE brand_opreme ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE skate_park ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE trik ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE skejter ALTER COLUMN id RESTART WITH 1;" +
            "ALTER TABLE korisnik ALTER COLUMN id RESTART WITH 1;";


    public void delete(){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(delete)){
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteWithScript() throws IOException {
        DatabaseUtil.deleteData();
    }
}
