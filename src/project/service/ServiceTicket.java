package project.service;

import project.bin.Ticket;
import project.repository.RepositoryTicket;

import java.sql.SQLException;
import java.util.List;

public class ServiceTicket{
    RepositoryTicket repositoryTicket;

    public ServiceTicket(RepositoryTicket repositoryTicket) {
        this.repositoryTicket = repositoryTicket;
    }

    public boolean create(Ticket ticket) throws ClassNotFoundException, SQLException {
        return repositoryTicket.create(ticket);
    }

    public Ticket read(int id) throws SQLException, ClassNotFoundException {
        return repositoryTicket.read(id);
    }

    public Ticket update(Ticket ticket, int id) throws SQLException, ClassNotFoundException {
        return repositoryTicket.update(ticket,id);
    }

    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return repositoryTicket.delete(id);
    }

    public List<Ticket> readAll() throws SQLException, ClassNotFoundException {
        return repositoryTicket.readAll();

    }

    public List<Ticket> readAllTicketTimeTable(int idTimeTable) throws SQLException, ClassNotFoundException {
        return repositoryTicket.readAllTicketTimeTable(idTimeTable);
    }

    public List<Ticket> readAllTicketUser(int idUser) throws SQLException, ClassNotFoundException {
        return repositoryTicket.readAllTicketUser(idUser);
    }
}
