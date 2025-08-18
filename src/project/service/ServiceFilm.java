package project.service;

import project.bin.Film;
import project.repository.RepositoryFilm;

import java.sql.SQLException;
import java.util.List;

public class ServiceFilm  {
    RepositoryFilm repositoryFilm;

    public ServiceFilm(RepositoryFilm repositoryFilm) {
        this.repositoryFilm = repositoryFilm;
    }

    public boolean create(Film film) throws ClassNotFoundException, SQLException {
        return repositoryFilm.create(film);
    }


    public Film read(int id) throws SQLException, ClassNotFoundException {
        return repositoryFilm.read(id);
    }


    public Film update(Film film, int id) throws SQLException, ClassNotFoundException {
        return repositoryFilm.update(film,id);
    }


    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return repositoryFilm.delete(id);
    }


    public List<Film> readAll() throws SQLException, ClassNotFoundException {
        return repositoryFilm.readAll();
    }
}
