package project.reader_writer;

import project.connector.AbstractConnection;
import project.bin.Ticket;
import project.bin.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DBReader {
    public List<User> read() {
        Connection conn;

        {
            try {
                conn = AbstractConnection.get();
                PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users");
                stmt.execute();
                int id;
                String login;
                String password;
                int userLvl;
                List<Ticket> tickets;
                List<User> users = new ArrayList<>();
                ResultSet rs = stmt.getResultSet();
                while (rs.next()) {
                    id = rs.getInt("id");
                    login = rs.getString("login");
                    password = rs.getString("password");
                    userLvl = rs.getInt("userLvl");
                    User user = new User(id,login,password,userLvl);
                    users.add(user);

                }
                return users;

            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
