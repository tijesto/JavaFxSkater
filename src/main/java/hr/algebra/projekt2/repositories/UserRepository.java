package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.exceptions.UserNotFoundException;
import hr.algebra.projekt2.moduls.User;
import hr.algebra.projekt2.utils.DatabaseUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private String get_user_by_name = "select * from korisnik where korisnickoIme = ?";
    private String add_user = "insert into korisnik (korisnickoIme, lozinka, administrator) values(?, ?, ?)";
    private String getAll = "select * from korisnik";

    public User getUserByName(String name) throws UserNotFoundException {
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(get_user_by_name)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("korisnickoIme"));
                user.setPassword(rs.getString("lozinka"));
                user.setAdmin(rs.getBoolean("administrator"));
                return user;
            }else{
                throw new UserNotFoundException();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void addUser(User user){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(add_user)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setBoolean(3, user.isAdmin());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> getAll(){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(getAll)) {
            ResultSet rs = ps.executeQuery();
            List<User> users = new ArrayList<>();
            while(rs.next()){
                User user = setUser(rs);
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<User> getUserByNameOptional(String name){
        try(PreparedStatement ps = DatabaseUtil.getConnection().prepareStatement(get_user_by_name)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("korisnickoIme"));
                user.setPassword(rs.getString("lozinka"));
                user.setAdmin(rs.getBoolean("administrator"));

                return Optional.of(user);
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private User setUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setName(rs.getString("korisnickoIme"));
        user.setPassword(rs.getString("lozinka"));
        user.setAdmin(rs.getBoolean("administrator"));
        return user;
    }
}
