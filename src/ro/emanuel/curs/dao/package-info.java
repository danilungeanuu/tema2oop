package ro.emanuel.curs.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.curs.helpers.DBHelper;
import ro.emanuel.curs.pojo.Curs;

public class CursDAO {
	
	public static ArrayList<Curs>> getAll() throws SQLException {
		
		ArrayList<Curs> result = new ArrayList<Curs>();
		
		// Open connection to DB
		Connection con = DBHelper.getConnection();
		
		// Create SQL statement
		Statement stmt = con.createStatement();
		
		// Execute the query
		String query = "select * from curs";
		ResultSet rs = stmt.executeQuery(query);
		
		// Process the result as ResultSet object
		while (rs.next()) {
			int id = rs.getInt("id");
			String nume = rs.getString("nume");
			String prenume = rs.getString("prenume");
			String nota = rs.getString("nota");
			String absente = rs.getString("absente");
			
			Curs c = new Curs(id, nume, prenume, nota, absente);
			result.add(c);
			
		}
		
		// Close the connection
		DBHelper.closeConnection();
		
		return result;
		
		
	}
	
	public static void createBank(Curs x) throws SQLException {
		Connection con = DBHelper.getConnection();
		String query = "insert into curs (nume, prenume, nota, absente) values (?, ?, ?, ?)";
		PreparedStatement s = con.prepareStatement(query);
		s.setString(1, x.getNume());
		s.setString(2, x.getPrenume());
		s.setString(3, x.getNota());
		s.setString(4, x.getAbsente());
		

		s.execute();
		
		DBHelper.closeConnection();
	}
	
	public static boolean deleteCurs(int id) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		String query = "delete from curs where id = " + id;
		
		Statement s = con.createStatement();
		int affectedRows = s.executeUpdate(query);
		
		DBHelper.closeConnection();
		
		return affectedRows > 0;
	}
	
	public static void updateCurs(Curs c) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		String query = "update curs set nume = ?, prenume = ?, nota = ?, absente = ? where id = ?";
		PreparedStatement s = con.prepareStatement(query);
		
		s.setString(1, b.getNume());
		s.setString(2, b.getPrenume());
		s.setString(3, b.getNota());
		s.setString(4, b.getAbsente());
		
		s.setInt(5, b.getId());
		
		s.execute();
		
		DBHelper.closeConnection();
		
		
	}

}