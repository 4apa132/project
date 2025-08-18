package project.service;

import project.bin.User;
import project.repository.RepositoryUser;

import java.sql.SQLException;
import java.util.List;

public class ServiceUser {
    public boolean searchUser(String login) throws SQLException, ClassNotFoundException {
        return repositoryUser.searchUser(login);
    }

    RepositoryUser repositoryUser;

    public ServiceUser(RepositoryUser repositoryUser) {
        this.repositoryUser = repositoryUser;
    }

    public boolean create(User user) throws ClassNotFoundException, SQLException {
        return repositoryUser.create(user);
    }


    public User read(int id) throws SQLException, ClassNotFoundException {
        return repositoryUser.read(id);
    }


    public User update(User user, int id) throws ClassNotFoundException, SQLException {
        return repositoryUser.update(user,id);
    }


    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return repositoryUser.delete(id);
    }

    public List<User> readAll() throws SQLException, ClassNotFoundException {
        return repositoryUser.readAll();
    }

    public User read(String login, String password) throws SQLException, ClassNotFoundException {
        return repositoryUser.read(login, password);
    }
}
