package ro.emanuel.persoane.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.persoane.helpers.DBHelper;
import ro.emanuel.persoane.pojo.Persoane;

public class PersoaneDAO {
	
	public static ArrayList<Persoane> getAll() throws SQLException {
		
		ArrayList<Persoane> result = new ArrayList<Persoane>();
		
		// Open connection to DB
		Connection con = DBHelper.getConnection();
		
		// Create SQL statement
		Statement stmt = con.createStatement();
		
		// Execute the query
		String query = "select * from persoane";
		ResultSet rs = stmt.executeQuery(query);
		
		// Process the result as ResultSet object
		while (rs.next()) {
			int id = rs.getInt("id");
			String nume = rs.getString("nume");
			String prenume = rs.getString("prenume");
			String varsta = rs.getString("varsta");
			String cod = rs.getString("cod");
			
			Persoane p = new Persoane(id, nume, prenume, varsta, cod);
			result.add(p);
			
		}
		
		// Close the connection
		DBHelper.closeConnection();
		
		return result;
		
		
	}
	
	public static void createPersoane(Persoane x) throws SQLException {
		Connection con = DBHelper.getConnection();
		String query = "insert into persoane (nume, prenume, varsta, cod) values (?, ?, ?, ?)";
		PreparedStatement s = con.prepareStatement(query);
		s.setString(1, x.getNume());
		s.setString(2, x.getPrenume());
		s.setString(3, x.getVarsta());
		s.setString(3, x.getCod());

		s.execute();
		
		DBHelper.closeConnection();
	}
	
	public static boolean deletePersoane(int id) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		String query = "delete from persoane where id = " + id;
		
		Statement s = con.createStatement();
		int affectedRows = s.executeUpdate(query);
		
		DBHelper.closeConnection();
		
		return affectedRows > 0;
	}
	
	public static void updatePersoane(Persoane p) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		String query = "update persoane set nume = ?, prenume = ?, varsta = ?, cod = ? where id = ?";
		PreparedStatement s = con.prepareStatement(query);
		
		s.setString(1, p.getNume());
		s.setString(2, p.getPrenume());
		s.setString(3, p.getVarsta());
		s.setString(3, p.getCod());
		s.setInt(4, p.getId());
		
		s.execute();
		
		DBHelper.closeConnection();
		
		
	}

}