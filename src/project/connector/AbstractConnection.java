package project.connector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class AbstractConnection {
    private static final String url = "jdbc:mysql://MySQL-5.7/Cinema";
    private static final String username = "root";
    private static final String password = "";
    private static final String driver = "com.mysql.jdbc.Driver";
    private static Connection conn = null;


    public static Connection get() throws ClassNotFoundException {
try{
    Class.forName(driver);
    if(conn==null){
        conn = DriverManager.getConnection(url,username,password);
    }
} catch (SQLException e) {
    throw new RuntimeException(e);
}
        return conn;
    }
    public static Connection close(){
        try{
            if (conn!=null){
                conn.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
