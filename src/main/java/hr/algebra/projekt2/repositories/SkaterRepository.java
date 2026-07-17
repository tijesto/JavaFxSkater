package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.*;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SkaterRepository implements Repository<Skater> {
    BrandRepository brandRepository = new BrandRepository();
    CompetitionRepository competitionRepository = new CompetitionRepository();
    SkateParkRepository skateParkRepository = new SkateParkRepository();
    TrickRepository trickRepository = new TrickRepository();


    private static final String getAll = "select * from skejter";
    private static final String getById = "select * from skejter where id = ?";
    private static final String getByName = "select * from skejter where ime = ?";
    private static final String deleteById = "delete skejter where id = ?";
    private static final String addSkater = "insert into skejter (ime, nadimak, stance, datum_rodenja, nacionalnost, fotografija) " +
            "values (?, ?, ?, ?, ?, ?)";

    private static final String getBrandsIds = "select brand_id id from skejter_brand where skejter_id = ?";
    private static final String getCompetitionsIds = "select natjecanje_id id from skejter_natjecanje where skejter_id = ?";
    private static final String getSkateParksIds = "select park_id id from skejter_park where skejter_id = ?";
    private static final String getTricksIds = "select trik_id id from skejter_trik where skejter_id = ?";

    private static final String addRelationSkaterTrick = "merge into skejter_trik (skejter_id, trik_id) values(?, ?)";
    private static final String addRelationSkaterPark = "merge into skejter_park (skejter_id, park_id) values(?, ?)";
    private static final String addRelationSkaterBrand = "merge into skejter_brand (skejter_id, brand_id) values(?, ?)";
    private static final String addRelationSkaterCompetition = "merge into skejter_natjecanje (skejter_id, natjecanje_id) values(?, ?)";

    @Override
    public List<Skater> getAll() {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)) {
            List<Skater> skaterList = new ArrayList<>();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Skater skater = setSkater(rs);
                setBrands(skater);
                setCompatitions(skater);
                setSkateParks(skater);
                setTricks(skater);
                skaterList.add(skater);
            }
            return skaterList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Skater getById(int id) throws NotFound {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getById)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Skater skater = setSkater(rs);
                return skater;
            } else {
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String getNameById(int id) throws NotFound{
        try(CallableStatement cs = DatabaseUtil.getConnection().prepareCall("call GET_SKATER(?)")){
            cs.setInt(1, id);
            ResultSet rs = cs.executeQuery();
            String name = null;
            if(rs.next()){
                name = rs.getString(1);
                if(name == null){
                    throw new NotFound();
                }

            }
            return name;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Skater getByName(String name) throws NotFound {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Skater skater = setSkater(rs);
                setBrands(skater);
                setCompatitions(skater);
                setSkateParks(skater);
                setTricks(skater);
                return skater;
            } else {
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void deleteById(int id) {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(deleteById)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void add(Skater entity) {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addSkater)) {
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getNickname());
            ps.setString(3, entity.getStance());
            ps.setDate(4, new java.sql.Date(entity.getBirthDate().getTime()));
            ps.setString(5, entity.getNationality());
            ps.setString(6, entity.getPhoto());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void addSkaterComplete(Skater entity){
        add(entity);
        int skater_id;
        try {
            skater_id = getByName(entity.getName()).getId();
        } catch (NotFound e) {
            throw new RuntimeException(e);
        }

        for(Trick trick : entity.getTricks()){
            try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addRelationSkaterTrick)){
                ps.setInt(1, skater_id);
                ps.setInt(2, trick.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        for(Brand brand : entity.getBrands()){
            try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addRelationSkaterBrand)){
                ps.setInt(1, skater_id);
                ps.setInt(2, brand.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        for(Competition competition: entity.getCompetitions()){
            try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addRelationSkaterCompetition)){
                ps.setInt(1, skater_id);
                ps.setInt(2, competition.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        for(SkatePark skatePark : entity.getSkateParks()){
            try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addRelationSkaterPark)){
                ps.setInt(1, skater_id);
                ps.setInt(2, skatePark.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private Skater setSkater(ResultSet rs) throws SQLException {
        Skater skater = new Skater();
        skater.setId(rs.getInt("id"));
        skater.setName(rs.getString("ime"));
        skater.setNickname(rs.getString("nadimak"));
        skater.setStance(rs.getString("stance"));
        skater.setBirthDate(rs.getDate("datum_rodenja"));
        skater.setNationality(rs.getString("nacionalnost"));
        skater.setPhoto(rs.getString("fotografija"));
        return skater;
    }

    private void setBrands(Skater skater) throws SQLException {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getBrandsIds)) {
            ps.setInt(1, skater.getId());
            ResultSet rs = ps.executeQuery();
            List<Brand> brandList = new ArrayList<>();
            while (rs.next()) {
                brandList.add(brandRepository.getById(rs.getInt("id")));
            }
            skater.setBrands(brandList);
        } catch (NotFound e) {
            throw new RuntimeException();
        }
    }

    private void setTricks(Skater skater) throws SQLException {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getTricksIds)) {
            ps.setInt(1, skater.getId());
            ResultSet rs = ps.executeQuery();
            List<Trick> trickList = new ArrayList<>();
            while (rs.next()) {
                trickList.add(trickRepository.getById(rs.getInt("id")));
            }
            skater.setTricks(trickList);
        } catch (NotFound e) {
            throw new RuntimeException();
        }
    }

    private void setSkateParks(Skater skater) throws SQLException {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getSkateParksIds)) {
            ps.setInt(1, skater.getId());
            ResultSet rs = ps.executeQuery();
            List<SkatePark> skateParkList = new ArrayList<>();
            while (rs.next()) {
                skateParkList.add(skateParkRepository.getById(rs.getInt("id")));
            }
            skater.setSkateParks(skateParkList);
        } catch (NotFound e) {
            throw new RuntimeException();

        }
    }

    private void setCompatitions(Skater skater) throws SQLException {
        try (PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getCompetitionsIds)) {
            ps.setInt(1, skater.getId());
            ResultSet rs = ps.executeQuery();
            List<Competition> competitionList = new ArrayList<>();
            while (rs.next()) {
                competitionList.add(competitionRepository.getById(rs.getInt("id")));
            }
            skater.setCompetitions(competitionList);
        } catch (NotFound e) {
            throw new RuntimeException();

        }
    }
}
