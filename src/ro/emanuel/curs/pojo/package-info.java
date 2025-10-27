package ro.emanuel.bank.pojo;

public class Bank {

	private int id;
	private String nume;
	private String prenume;
	private String nota;
	private String absente;

	public Bank(int id, String nume, String prenume, String nota, String absente) {
		super();
		this.id = id;
		this.nume = nume;
		this.prenume = prenume;
		this.nota = nota;
		this.absente = absente;
	}
	
	public Bank(String nume, String prenume, String nota, String absente) {
		super();
		this.nume = nume;
		this.prenume = prenume;
		this.nota = nota;
		this.absente = absente;
	}

	public Curs() {
		super();
	}

	public int getId() {
		return id;
	}

	public String getNume() {
		return nume;
	}

	public String getPrenume() {
		return prenume;
	}

	public String getNota() {
		return nota;
	}
	
	public String getAbsente() {
		return absente;
	}

	@Override
	public String toString() {
		return "Bank [id=" + id + ", nume=" + nume + ", prenume=" + prenume + ", nota=" + nota + ", absente=" + absente + "]";
	}
	
	

}