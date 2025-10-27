package ro.emanuel.curs;

import java.sql.SQLException;
import java.util.ArrayList;

import ro.emanuel.curs.dao.CursDAO;
import ro.emanuel.curs.pojo.Curs;

public class MainCursDAO {

	public static void main(String[] args) throws SQLException {

		// aducem din baza de date toate inregistrarile 
		ArrayList<Curs> curss = CursDAO.getAll();
		
		
		// insert, update
//		Curs x = new Curs("radu", "vasile", "9", "2");
//		CursDAO.createCurs(x);
		
		// delete by id, get by id
		boolean deleted = CursDAO.deleteCurs(7);
		
		if (deleted == true) System.out.println("Curs deleted!");
		else System.out.println("Curs not deleted!");
		
		// afisam lista tuturor cursurilor
		for (Curs c:curss) {
			System.out.println(c);
		}
		
		Curs x2 = new Curs(2, "mihai", "vasile", "10", "2");
		
		CursDAO.updateCurs(x2);
		
	}

}