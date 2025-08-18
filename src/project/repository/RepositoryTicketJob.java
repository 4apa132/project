package project.repository;

import project.connector.AbstractConnection;
import project.bin.Ticket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepositoryTicketJob implements RepositoryTicket {
    @Override
    public boolean create(Ticket ticket) throws ClassNotFoundException, SQLException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO ticket(idUser,idFilm) VALUES (?,?)");
        stmt.setInt(1,ticket.getIdUser());
        stmt.setInt(2,ticket.getIdTimeTable());
        stmt.execute();
        return true;
    }

    @Override
    public Ticket read(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT FROM ticket WHERE id=?");
        int idUser;
        int idFilm;
        int place;
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        idUser = rs.getInt("idUser");
        idFilm = rs.getInt("idFilm");
        place = rs.getInt("place");
        Ticket ticket = new Ticket(id, idUser, idFilm,place);
        return ticket;
    }

    @Override
    public Ticket update(Ticket ticket, int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("UPDATE ticket SET idUser=?, idFilm=? WHERE id=?");
        stmt.setInt(3, id);
        stmt.setInt(1,ticket.getIdUser());
        stmt.setInt(2,ticket.getIdTimeTable());
        stmt.execute();

        return ticket;
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM ticket WHERE id=?");
        stmt.setInt(1, id);
        stmt.execute();
        return true;
    }

    @Override
    public List<Ticket> readAll() throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ticket");
        int id;
        int idUser;
        int idFilm;
        int place;
        List<Ticket> tickets = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            idUser = rs.getInt("idUser");
            idFilm = rs.getInt("idFilm");
            place = rs.getInt("place");
            Ticket ticket = new Ticket(id, idUser, idFilm, place);
            tickets.add(ticket);
        }
        return tickets;
    }

    public List<Ticket> readAllTicketTimeTable(int idTimeTable) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ticket WHERE idTimeTable=?");
        stmt.setInt(1,idTimeTable);
        int id;
        int idUser;
        int place;
        List<Ticket> tickets = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            id = rs.getInt("id");
            idUser = rs.getInt("idUser");
            place = rs.getInt("place");
            Ticket ticket = new Ticket(id, idUser, idTimeTable, place);
            tickets.add(ticket);
        }
        return tickets;
    }

    @Override
    public List<Ticket> readAllTicketUser(int idUser) throws SQLException, ClassNotFoundException {
        Connection conn;
        conn = AbstractConnection.get();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ticket WHERE idUser=?");
        stmt.setInt(1,idUser);
        int id;
        int idFilm;
        int place;
        List<Ticket> tickets = new ArrayList<>();
        stmt.execute();
        ResultSet rs = stmt.getResultSet();
        while (rs.next()) {
            idFilm = rs.getInt("idFilm");
            id = rs.getInt("id");
            place = rs.getInt("place");
            Ticket ticket = new Ticket(id, idUser, idFilm, place);
            tickets.add(ticket);
        }
        return tickets;
    }
}
