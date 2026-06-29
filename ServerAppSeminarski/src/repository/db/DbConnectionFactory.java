/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;
import util.MyConstants;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.util.Properties;

/**
 *
 * @author pc
 */
public class DbConnectionFactory {
    private Connection connection;
    private static DbConnectionFactory instance;
    
    private DbConnectionFactory() throws SQLException, Exception {
            try{
            Properties prop=new Properties();
            prop.load(new FileInputStream(MyConstants.DB_CONFIG_FILE_NAME));
            String url=prop.getProperty(MyConstants.DB_CONFIG_URL);
            String username=prop.getProperty(MyConstants.DB_CONFIG_USERNAME);
            String password=prop.getProperty(MyConstants.DB_CONFIG_PASSWORD);
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/seminarski", "root", "");
            connection.setAutoCommit(false);
        }catch(SQLException ex){
            throw new SQLException("Connection is not created!");
        }
    }
    
    public Connection getConnection() {
        return connection;
    }

    public static DbConnectionFactory getInstance() throws Exception {
        if (instance == null) {
            instance = new DbConnectionFactory();
        }
        return instance;
    }
}
