package project.repository;

import project.bin.User;

import java.sql.SQLException;
import java.util.List;

public interface RepositoryUser {

    boolean create(User user) throws ClassNotFoundException, SQLException;
    User read(int id) throws SQLException, ClassNotFoundException;
    User update(User user, int id) throws SQLException, ClassNotFoundException;
    boolean delete(int id) throws SQLException, ClassNotFoundException;
    List<User> readAll() throws SQLException, ClassNotFoundException;
    User read(String login,String password) throws SQLException, ClassNotFoundException;
    boolean searchUser(String login) throws SQLException, ClassNotFoundException;
}

