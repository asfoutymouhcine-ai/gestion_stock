package stockpulse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {
	private static final String URL = "jdbc:mysql://localhost:3306/stock_plus" ;
	
	private static final String USER= "root";
	private static final String PASSWORD="";
	
	public static Connection getConnection() {
		try {
			Connection cnx = DriverManager.getConnection(URL,USER,PASSWORD);
			
			System.out.println("cnx reussite");
			return cnx;
			
			
		} catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
            return null;
        }
	}

}
