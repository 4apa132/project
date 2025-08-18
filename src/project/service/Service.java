package project.service;


import project.bin.Film;
import project.bin.Ticket;
import project.bin.TimeTable;
import project.bin.User;

import java.sql.SQLException;
import java.util.List;

public class Service {
    ServiceFilm serviceFilm;
    ServiceTicket serviceTicket;
    ServiceUser serviceUser;
    ServiceTimeTable serviceTimeTable;

    public boolean createTimeTable(TimeTable timeTable) throws ClassNotFoundException, SQLException {
        return serviceTimeTable.create(timeTable);
    }

    public TimeTable readTimeTable(int id) throws SQLException, ClassNotFoundException {
        return serviceTimeTable.read(id);
    }

    public TimeTable updateTimeTable(TimeTable timeTable, int id) throws SQLException, ClassNotFoundException {
        return serviceTimeTable.update(timeTable, id);
    }

    public boolean deleteTimeTable(int id) throws SQLException, ClassNotFoundException {
        return serviceTimeTable.delete(id);
    }

    public List<TimeTable> readAllTimeTable() throws SQLException, ClassNotFoundException {
        return serviceTimeTable.readAll();
    }

    public Service(ServiceFilm serviceFilm, ServiceTicket serviceTicket, ServiceUser serviceUser,ServiceTimeTable serviceTimeTable) {
        this.serviceFilm = serviceFilm;
        this.serviceTicket = serviceTicket;
        this.serviceUser = serviceUser;
        this.serviceTimeTable = serviceTimeTable;
    }

    public boolean createUser(User user) throws ClassNotFoundException, SQLException {
        return serviceUser.create(user);
    }

    public User readUser(int id) throws SQLException, ClassNotFoundException {
        return serviceUser.read(id);
    }

    public User updateUser(User user, int id) throws ClassNotFoundException, SQLException {
        return serviceUser.update(user, id);
    }

    public boolean deleteUser(int id) throws SQLException, ClassNotFoundException {
        return serviceUser.delete(id);
    }

    public List<User> readAllUser() throws SQLException, ClassNotFoundException {
        return serviceUser.readAll();
    }

    public boolean createTicket(Ticket ticket) throws ClassNotFoundException, SQLException {
        return serviceTicket.create(ticket);
    }

    public Ticket readTicket(int id) throws SQLException, ClassNotFoundException {
        return serviceTicket.read(id);
    }

    public Ticket updateTicket(Ticket ticket, int id) throws SQLException, ClassNotFoundException {
        return serviceTicket.update(ticket, id);
    }

    public boolean deleteTicket(int id) throws SQLException, ClassNotFoundException {
        return serviceTicket.delete(id);
    }

    public List<Ticket> readAllTicket() throws SQLException, ClassNotFoundException {
        return serviceTicket.readAll();
    }

    public boolean createFilm(Film film) throws ClassNotFoundException, SQLException {
        return serviceFilm.create(film);
    }

    public Film readFilm(int id) throws SQLException, ClassNotFoundException {
        return serviceFilm.read(id);
    }

    public Film updateFilm(Film film, int id) throws SQLException, ClassNotFoundException {
        return serviceFilm.update(film, id);
    }

    public boolean deleteFilm(int id) throws SQLException, ClassNotFoundException {
        return serviceFilm.delete(id);
    }

    public List<Film> readAllFilm() throws SQLException, ClassNotFoundException {
        return serviceFilm.readAll();
    }

    public User readUser(String login, String password) throws SQLException, ClassNotFoundException {
        return serviceUser.read(login, password);
    }

    public List<Ticket> readAllTicketTimeTable(int idTimeTable) throws SQLException, ClassNotFoundException {
        return serviceTicket.readAllTicketTimeTable(idTimeTable);
    }

    public List<Ticket> readAllTicketUser(int idUser) throws SQLException, ClassNotFoundException {
        return serviceTicket.readAllTicketUser(idUser);
    }

    public boolean searchUser(String login) throws SQLException, ClassNotFoundException {
        return serviceUser.searchUser(login);
    }

    public List<TimeTable> readAllTimeTablesForFilm(int idFilm) throws SQLException, ClassNotFoundException {
        return serviceTimeTable.readAllTimeTablesForFilm(idFilm);
    }
}
