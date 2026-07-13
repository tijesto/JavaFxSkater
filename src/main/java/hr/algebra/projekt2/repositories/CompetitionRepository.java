package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.Competition;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompetitionRepository implements Repository<Competition> {
    private static final String getAll = "select * from natjecanje";
    private static final String getById = "select * from natjecanje where id = ?";
    private static final String getByName = "select * from natjecanje where ime = ?";
    private static final String deleteById = "delete natjecanje where id = ?";
    private static final String addCompetition = "insert into natjecanje (naziv, datum, lokacija) " +
            "values (?, ?, ?)";



    @Override
    public List<Competition> getAll() {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)){
            ResultSet rs = ps.executeQuery();
            List<Competition> competitionList = new ArrayList<>();
            while(rs.next()){
                Competition competition = setCompetition(rs);
                competitionList.add(competition);
            }
            return competitionList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Competition getById(int id) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getById)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Competition competition = setCompetition(rs);
                return competition;
            }else {
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Competition getByName(String name) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Competition competition = setCompetition(rs);
                return competition;
            }else {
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
    public void add(Competition entity) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addCompetition)){
            ps.setString(1, entity.getName());
            ps.setDate(2, new java.sql.Date(entity.getDate().getTime()));
            ps.setString(3, entity.getLocation());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Competition setCompetition(ResultSet rs) throws SQLException {
        Competition competition = new Competition();
        competition.setId(rs.getInt("id"));
        competition.setName(rs.getString("naziv"));
        competition.setDate(rs.getDate("datum"));
        competition.setLocation(rs.getString("lokacija"));
        return competition;
    }
}
