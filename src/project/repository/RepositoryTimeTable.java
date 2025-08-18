package project.repository;

import project.bin.TimeTable;

import java.sql.SQLException;
import java.util.List;

public interface RepositoryTimeTable {

    boolean create(TimeTable timeTable) throws ClassNotFoundException, SQLException;
    TimeTable read(int id) throws SQLException, ClassNotFoundException;
    TimeTable update(TimeTable timeTable, int id) throws SQLException, ClassNotFoundException;
    boolean delete(int id) throws SQLException, ClassNotFoundException;
    List<TimeTable> readAll() throws SQLException, ClassNotFoundException;
    List<TimeTable> readAllTimeTablesForFilm(int idFilm) throws SQLException, ClassNotFoundException;
}
