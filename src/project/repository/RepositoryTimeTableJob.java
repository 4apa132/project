package project.repository;

import project.connector.AbstractConnection;
import project.bin.TimeTable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static project.parser.DateTimeParser.*;

public class RepositoryTimeTableJob implements RepositoryTimeTable{

    @Override
    public boolean create(TimeTable timeTable) throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO TimeTable(id,idFilm,dateTime) VALUES (?,?,?,?)");
        stmt.setInt(1, timeTable.getId());
        stmt.setInt(2, timeTable.getIdFilm());
        stmt.setString(4, getDateTimeToString(timeTable.getDateTime()));
        stmt.execute();
        return false;
    }

    @Override
    public TimeTable read(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM TimeTable  WHERE id=?");
        stmt.setInt(1, id);
        int idFilm;
        LocalDateTime dateTime;
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            idFilm = rs.getInt("idFilm");
            dateTime = getStringToDateTime(rs.getString("dateTime"));
            TimeTable timeTable = new TimeTable(id,idFilm,dateTime);
            return timeTable;
        }

        return null;
    }

    @Override
    public TimeTable update(TimeTable timeTable, int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("UPDATE TimeTable SET idFilm=?,dateTime=? WHERE id=?");
        stmt.setInt(3, id);
        stmt.setInt(1, timeTable.getIdFilm());
        stmt.setString(2, getDateTimeToString(timeTable.getDateTime()));
        stmt.execute();
        return timeTable;
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM TimeTable WHERE id=?");
        stmt.setInt(1, id);
        stmt.execute();
        return false;
    }

    @Override
    public List<TimeTable> readAll() throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM TimeTable");
        int id;
        int idFilm;
        LocalDateTime dateTime;
        List<TimeTable> timeTables = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            idFilm = rs.getInt("idFilm");
            dateTime = getStringToDateTime(rs.getString("dateTime"));
            TimeTable timeTable = new TimeTable(id,idFilm,dateTime);
            timeTables.add(timeTable);
        }
        return timeTables;
    }

    public List<TimeTable> readAllTimeTablesForFilm(int idFilm) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM TimeTable WHERE idFilm=?");
        stmt.setInt(1,idFilm);
        int id;
        LocalDateTime dateTime;
        List<TimeTable> timeTables = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            dateTime = getStringToDateTime(rs.getString("dateTime"));
            TimeTable timeTable = new TimeTable(id,idFilm,dateTime);
            timeTables.add(timeTable);
        }
        return timeTables;
    }
}
