package project.repository;

import project.bin.Film;

import java.sql.SQLException;
import java.util.List;

public interface RepositoryFilm {

    boolean create(Film film) throws ClassNotFoundException, SQLException;
    Film read(int id) throws SQLException, ClassNotFoundException;
    Film update(Film film, int id) throws SQLException, ClassNotFoundException;
    boolean delete(int id) throws SQLException, ClassNotFoundException;
    List<Film> readAll() throws SQLException, ClassNotFoundException;
}
