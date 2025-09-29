
public class Maquina {
	private int id;
	private String tipo;
	public Maquina(int id, String tipo) {
		this.id = id;
		this.tipo = tipo;
	}
	public int getId() {
		return id;
	}
	public String getTipo() {
		return tipo;
	}
	public void mostrarInfo() {
		System.out.println("identificacion de maquina"+id);
		System.out.println("Tipo de maquina"+tipo);
	}

}
