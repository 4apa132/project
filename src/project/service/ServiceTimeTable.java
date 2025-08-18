package project.service;

import project.bin.TimeTable;
import project.repository.RepositoryTimeTable;
import project.repository.RepositoryTimeTableJob;

import java.sql.SQLException;
import java.util.List;

public class ServiceTimeTable {
    RepositoryTimeTable repositoryTimeTable = new RepositoryTimeTableJob();

    public ServiceTimeTable(RepositoryTimeTable repositoryTimeTable) {
        this.repositoryTimeTable = repositoryTimeTable;
    }

    public boolean create(TimeTable timeTable) throws ClassNotFoundException, SQLException {
        return repositoryTimeTable.create(timeTable);
    }

    public TimeTable read(int id) throws SQLException, ClassNotFoundException {
        return repositoryTimeTable.read(id);
    }

    public TimeTable update(TimeTable timeTable, int id) throws SQLException, ClassNotFoundException {
        return repositoryTimeTable.update(timeTable, id);
    }

    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return repositoryTimeTable.delete(id);
    }

    public List<TimeTable> readAll() throws SQLException, ClassNotFoundException {
        return repositoryTimeTable.readAll();
    }

    public List<TimeTable> readAllTimeTablesForFilm(int idFilm) throws SQLException, ClassNotFoundException {
        return repositoryTimeTable.readAllTimeTablesForFilm(idFilm);
    }
}
