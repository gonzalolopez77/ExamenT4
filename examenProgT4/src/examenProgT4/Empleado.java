package examenProgT4;

public class Empleado {

	//Atributos
	private String dni;
	private String nombre;
	private double salarioBase;
	private double porcentajeBonificacion;
	private static double precioHoraExtra;
	private double horasExtra;
	
	//getters y setters
	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public double getPorcentajeBonificacion() {
		return porcentajeBonificacion;
	}

	public void setPorcentajeBonificacion(double porcentajeBonificacion) {
		this.porcentajeBonificacion = porcentajeBonificacion;
	}

	public static double getPrecioHoraExtra() {
		return precioHoraExtra;
	}

	public static void setPrecioHoraExtra(double precioHoraExtra) {
		Empleado.precioHoraExtra = precioHoraExtra;
	}

	public double getHorasExtra() {
		return horasExtra;
	}

	public void setHorasExtra(double horasExtra) {
		this.horasExtra = horasExtra;
	}
	
	//Constructores
	public Empleado(String dni, String nombre, double porcentajeBonificacion, double salarioBase) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.porcentajeBonificacion = porcentajeBonificacion;
		this.salarioBase = salarioBase;
	}
	
	public Empleado(String dni, String nombre, double salarioBase, double porcentajeBonificacion, double horasExtra) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.salarioBase = salarioBase;
		this.porcentajeBonificacion = porcentajeBonificacion;
		this.horasExtra = horasExtra;
	}
	
	//Metodos
	/**
	 * Calcula el cobro total de todas las horas extra
	 * 
	 * @return total Cantidad a cobrar de todas las horas extra
	 */
	public double totalHorasExtra() {
		double totalHorasExtra;
		totalHorasExtra = this.horasExtra * this.precioHoraExtra;
		return totalHorasExtra;
	}
	
	/**
	 * Calcula el cobro de la bonificacion
	 * 
	 * @return bonificacion Devuelve el valor calculado de la bonificacion
	 */
	public double calculoBonificacion() {
		double bonificacion;
		bonificacion = (this.salarioBase * this.porcentajeBonificacion) / 100;
		return bonificacion;
	}
	
	/**
	 * Calcula el cobro total
	 * 
	 * @param totalHorasExtra Cantidad a cobrar de todas las horas extra
	 * 
	 * @return total Cantidad total a cobrar
	 */
	public double totalCobro(double totalHorasExtra, double bonificacion) {
		double total;
		total = this.salarioBase + bonificacion + totalHorasExtra;
		return total;
	}
	
	/**
	 * Imprime los datos de nuestros empleados
	 */
	public String toString() {
		double totalHorasExtra = totalHorasExtra();
		double bonificacion = calculoBonificacion();
		double totalCobro = totalCobro(totalHorasExtra, bonificacion);
		
		return this.dni + " - " + this.nombre + "\n" +
		"Salario Base: " + this.salarioBase + " | Bonificacion: " + bonificacion + " (" + this.porcentajeBonificacion + "%)\n" +
	     "Horas Extra: " + this.horasExtra + " | Total Bruto: " + totalCobro;
	}
	
	/**
	 * Asegura que no hay empleados repetidos
	 * 
	 * @param otroEmpleado El empleado con el que vamos a comparar
	 * 
	 * @return true Si hay un empleado igual o false si no hay otro igual
	 */
	public boolean mismoEmpleado(Empleado otroEmpleado) {
		if(this.dni.equals(otroEmpleado.getDni())) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * Comprueba quienes tienen una bonificacion mayor al 15%
	 * 
	 * @return true Si la bonificacion es mayor que el 15% o false si no lo es
	 */
	public boolean bonificacionMayor() {
		if(this.porcentajeBonificacion > 15) {
			return true;
		}else {
			return false;
		}
	}
}