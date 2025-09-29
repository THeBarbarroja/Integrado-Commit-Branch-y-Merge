
public class Empleado extends Persona {//HERENCIA
	private String sector;

	public Empleado(String nombre, int dni,String sector) {
		super(nombre, dni);
		this.sector=sector;
		
	}

	public String getSector() {
		return sector;
	}
	public void mostrarInfo() {
		System.out.println("Sector: "+sector);
	}
}
