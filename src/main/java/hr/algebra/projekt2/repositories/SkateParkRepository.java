package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.Competition;
import hr.algebra.projekt2.moduls.SkatePark;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SkateParkRepository implements Repository<SkatePark> {


    private static final String getAll = "select * from skate_park";
    private static final String getById = "select * from skate_park where id = ?";
    private static final String getByName = "select * from skate_park where ime = ?";
    private static final String deleteById = "delete skate_park where id = ?";
    private static final String addSkatePark = "insert into skate_park (naziv, grad) " +
            "values (?, ?)";

    @Override
    public List<SkatePark> getAll() {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)){
            ResultSet rs = ps.executeQuery();
            List<SkatePark> skateParkList = new ArrayList<>();
            while (rs.next()){
                SkatePark skatePark = setSkatePark(rs);
                skateParkList.add(skatePark);
            }
            return skateParkList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public SkatePark getById(int id) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getById)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                SkatePark skatePark = setSkatePark(rs);
                return skatePark;
            }else{
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public SkatePark getByName(String name) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                SkatePark skatePark = setSkatePark(rs);
                return skatePark;
            }else{
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(int id) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(deleteById)){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void add(SkatePark entity) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addSkatePark)){
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getCity());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private SkatePark setSkatePark(ResultSet rs) throws SQLException {
        SkatePark skatePark = new SkatePark();
        skatePark.setId(rs.getInt("id"));
        skatePark.setName(rs.getString("naziv"));
        skatePark.setCity(rs.getString("grad"));
        return skatePark;
    }
}
