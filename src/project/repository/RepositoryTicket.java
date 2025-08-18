package project.repository;

import project.bin.Ticket;

import java.sql.SQLException;
import java.util.List;

public interface RepositoryTicket{

    boolean create(Ticket ticket) throws ClassNotFoundException, SQLException;
    Ticket read(int id) throws SQLException, ClassNotFoundException;
    Ticket update(Ticket ticket, int id) throws SQLException, ClassNotFoundException;
    boolean delete(int id) throws SQLException, ClassNotFoundException;
    List<Ticket> readAll() throws SQLException, ClassNotFoundException;
    List<Ticket> readAllTicketTimeTable(int idTimeTable) throws SQLException, ClassNotFoundException;
    List<Ticket> readAllTicketUser(int idUser) throws SQLException, ClassNotFoundException;
}
