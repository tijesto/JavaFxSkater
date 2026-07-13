package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.interfaces.Repository;
import hr.algebra.projekt2.moduls.Brand;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BrandRepository implements Repository<Brand> {
    private static final String getAll = "select * from brand_opreme";
    private static final String getById = "select * from brand_opreme where id = ?";
    private static final String getByName = "select * from brand_opreme where ime = ?";
    private static final String deleteById = "delete brand_opreme where id = ?";
    private static final String addBrand = "insert into brand_opreme (naziv, tip_opreme) " +
            "values (?, ?)";

    @Override
    public List<Brand> getAll() {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)){
            ResultSet rs = ps.executeQuery();
            List<Brand> brandList = new ArrayList<>();
            while(rs.next()){
                Brand brand = setBrand(rs);
                brandList.add(brand);
            }
            return brandList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Brand getById(int id) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getById)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Brand brand = setBrand(rs);
                return brand;
            }else{
                throw new NotFound();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Brand getByName(String name) throws NotFound {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getByName)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Brand brand = setBrand(rs);
                return brand;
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
    public void add(Brand entity) {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(addBrand)){
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getType());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Brand setBrand(ResultSet rs) throws SQLException {
        Brand brand = new Brand();
        brand.setId(rs.getInt("id"));
        brand.setName(rs.getString("naziv"));
        brand.setType(rs.getString("tip_opreme"));
        return brand;
    }
}
