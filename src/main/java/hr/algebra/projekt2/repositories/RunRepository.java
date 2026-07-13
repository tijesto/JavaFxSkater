package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.Run;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RunRepository implements Repository<Run> {
    SkaterRepository skaterRepository = new SkaterRepository();

    private static final String getAll = "select * from run";
    private static final String addRun = "insert into run (skejter_id, naziv, trikovi) values(?, ?, ?)";
    private static final String getByName = "select * from run where naziv = ?";
    private static final String deleteById = "delete run where id = ?";



    @Override
    public List<Run> getAll() {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)){
            ResultSet rs = ps.executeQuery();
            List<Run> runList = new ArrayList<>();
            while(rs.next()){
                Run run = setRun(rs);
                runList.add(run);
            }
            return runList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NotFound e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Run getById(int id) throws NotFound {
        return null;
    }

    @Override
    public Run getByName(String name) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return setRun(rs);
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
    public void add(Run entity) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addRun)){
            ps.setInt(1, entity.getSkater().getId());
            ps.setString(2, entity.getName());
            ps.setString(3, entity.getTricks());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Run setRun(ResultSet rs) throws SQLException, NotFound {
        Run run = new Run();
        run.setId(rs.getInt("id"));
        run.setName(rs.getString("naziv"));
        run.setSkater(skaterRepository.getById(rs.getInt("skejter_id")));
        run.setTricks(rs.getString("trikovi"));
        return run;
    }
}
