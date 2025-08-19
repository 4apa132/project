package project.repository;

import project.connector.AbstractConnection;
import project.bin.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class RepositoryUserJob implements RepositoryUser {


    @Override
    public boolean create(User user) throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO Users(login,password,userLvl) VALUES (?,?,?)");

        stmt.setString(1, user.getLogin());
        stmt.setString(2, user.getPassword());
        stmt.setInt(3, user.getUserLvl());
        stmt.execute();

        return false;
    }

    @Override
    public User read(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users  WHERE id=?");
        stmt.setInt(1, id);
        String login;
        String password;
        int userLvl;
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            login = rs.getString("login");
            password = rs.getString("password");
            userLvl = rs.getInt("userLvl");
            User user = new User(id, login, password, userLvl);
            return user;
        }


        return null;
    }

    @Override
    public User update(User user, int id) throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("UPDATE Users SET login=?,password=?,userLvl=? WHERE id=?");
        stmt.setInt(4, id);
        stmt.setString(1, user.getLogin());
        stmt.setString(2, user.getPassword());
        stmt.setInt(3, user.getUserLvl());
        stmt.execute();

        return user;
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM Users WHERE id=?");
        stmt.setInt(1, id);
        stmt.execute();
        return true;
    }

    @Override
    public List<User> readAll() throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users");
        String login;
        String password;
        int id;
        int userLvl;
        List<User> users = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            login = rs.getString("login");
            password = rs.getString("password");
            userLvl = rs.getInt("userLvl");
            User user = new User(id, login, password, userLvl);
            users.add(user);
        }
        return users;
    }

    public User read(String login, String password) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users  WHERE login=? AND password=?");
        stmt.setString(1, login);
        stmt.setString(2, password);
        int id;
        int userLvl;
        stmt.execute();
        ResultSet rs = stmt.getResultSet();

        while (rs.next()) {
            id = rs.getInt("id");
            userLvl = rs.getInt("userLvl");
            User user = new User(id, login, password, userLvl);
            return user;
        }


        return null;
    }

    public boolean searchUser(String login) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users WHERE login=?");
        stmt.setString(1, login);
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        if (rs==null) {
            return false;
        }
        return true;
    }
}

