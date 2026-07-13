package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.Trick;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrickRepository implements Repository<Trick> {
    private static final String getAll = "select * from trik";
    private static final String getById = "select * from trik where id = ?";
    private static final String getByName = "select * from trik where naziv = ?";
    private static final String deleteById = "delete trik where id = ?";
    private static final String addTrick = "insert into trik (naziv) " +
            "values (?)";





    @Override
    public List<Trick> getAll() {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)){
            ResultSet rs = ps.executeQuery();
            List<Trick> trickList = new ArrayList<>();
            while(rs.next()){
                Trick trick = setTrick(rs);
                trickList.add(trick);
            }
            return trickList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Trick getById(int id) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getById)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Trick trick = setTrick(rs);
                return trick;
            }else{
                throw  new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Trick getByName(String name) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Trick trick = setTrick(rs);
                return trick;
            }else {
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(int id){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(deleteById)){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void add(Trick entity) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addTrick)){
            ps.setString(1, entity.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Trick setTrick(ResultSet rs) throws SQLException {
        Trick trick = new Trick();
        trick.setId(rs.getInt("id"));
        trick.setName(rs.getString("naziv"));
        return trick;
    }
}
