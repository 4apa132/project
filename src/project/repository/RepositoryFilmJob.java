package project.repository;

import project.connector.AbstractConnection;
import project.bin.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class RepositoryFilmJob implements RepositoryFilm {
    @Override
    public boolean create(Film film) throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO Films(name) VALUES (?)");
        stmt.setString(1,film.getName());
        stmt.execute();
        return true;
    }

    @Override
    public Film read(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Films WHERE id=?");
        stmt.setInt(1, id);
        String name;
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            name = rs.getString("name");
            Film film = new Film(id,name);
            return  film;
        }
        return null;
    }

    @Override
    public Film update(Film film, int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("UPDATE Films SET name=? WHERE id=?");
        stmt.setInt(3, id);
        stmt.setString(1,film.getName());
        stmt.execute();
        return film;
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM Films WHERE id=?");
        stmt.setInt(1, id);
        stmt.execute();
        return true;
    }

    @Override
    public List<Film> readAll() throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Films");
        int id;
        String name;
        List<Film> films = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            name = rs.getString("name");
            Film film = new Film(id,name);
            films.add(film);
        }
        return films;
    }
}
