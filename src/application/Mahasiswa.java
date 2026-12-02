package application;

public class Mahasiswa {
	private int id;
	private String nama;
	private String nim;
	
	public Mahasiswa(int id, String nama,String nim) {
		this.id = id;
		this.nama = nama;
		this.nim = nim;
	}
	
	public String getNama() {
		return nama;
	}	
	public int getId() {
		return id;
	}
	public String getNim() {
		return nim;
	}
	public void setNama(String nama) {
		this.nama = nama;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setNim(String nim) {
		this.nim = nim;
	}
}
