
public class Persona {
	private String nombre;
	private int dni;
	public Persona(String nombre, int dni) {
		this.nombre = nombre;
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public int getDni() {
		return dni;
	}
	
	public void mostrarInfo() {
		System.out.println("Nombre: "+nombre);
		System.out.println("Dni: "+dni);
	}

}
