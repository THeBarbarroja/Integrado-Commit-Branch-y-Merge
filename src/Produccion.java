
public class Produccion {
	private Empleado empleado;
	private Maquina maquina;
	
	public Produccion(Empleado empleado, Maquina maquina) {
		this.empleado = empleado;
		this.maquina = maquina;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public Maquina getMaquina() {
		return maquina;
	}
	public void mostrarInfo() {
		System.out.println("Empleado "+empleado);
		System.out.println("maquina "+maquina);
		
	}
}
