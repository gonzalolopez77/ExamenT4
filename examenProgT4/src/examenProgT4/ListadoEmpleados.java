package examenProgT4;

import java.util.ArrayList;

public class ListadoEmpleados {

	//Atributos
		private ArrayList<Empleado> lista;
		
		//Constructores
		public ListadoEmpleados() {
			this.lista = new ArrayList<>();
		}
		
		//Metodos
		/**
		 * Añade un nuevo empleado a nuestra lista
		 * 
		 * @param empleadoNuevo Nuestro objeto Empleado nuevo
		 * 
		 * @return true Si se ha añadido correctamente a la lista
		 */
		public boolean anadirEmpleado(Empleado empleadoNuevo) {
			if(buscarPorDni(empleadoNuevo.getDni()) != null) {
				return false;
			}
			this.lista.add(empleadoNuevo);
			return true;
		}
		
		/**
		 * Muestra todos los empleados de nuestra lista
		 * 
		 */
		public void listarTodos() {
			if(this.lista.isEmpty()) {
				System.out.println("La lista esta vacia.");
				return;
			}
			
			System.out.println("--Listado de Empleados--");
			for(int i = 0; i < this.lista.size(); i++) {
				Empleado empleado = this.lista.get(i);
				System.out.println(empleado);
				System.out.println("---------------------------------------");
			}
		}
		
		/**
		 * Buscar un empleado en la lista por su dni
		 * 
		 * @param dni DNI del empleado
		 * 
		 * @return empleado Devuelve el empleado si lo ha encontrado en la lista o null si no encuentra al empleado
		 */
		public Empleado buscarPorDni(String dni) {
			for(int i = 0; i < this.lista.size(); i++) {
				Empleado empleado = this.lista.get(i);
				if(empleado.getDni().equals(dni)) {
					return empleado;
				}
			}
			return null;
		}
		
		/**
		 * Modifica las horas extra
		 * 
		 * @param dni DNI del empleado
		 * @param horas Cambio de horas que vamos a hacer
		 * 
		 * @return true Si se cambia correctamente o false si no existe el empleado
		 */
		public boolean modificarHorasExtra(String dni, double horasExtra) {
			Empleado empleado = this.buscarPorDni(dni);
			if(empleado == null) {
				return false;
			}
			empleado.setHorasExtra(horasExtra);
			return true;
		}
		
		/**
		 * Modifica la bonificacion
		 * 
		 * @param dni DNI del empleado
		 * @param porcentaje Porcentaje de bonificacion
		 * 
		 * @return true Si se ha modificado con exito o false Si ese coche no existe
		 */
		public boolean modificarBonificacion(String dni, double porcentaje) {
			Empleado empleado = this.buscarPorDni(dni);
			if(empleado == null) {
				return false;
			}
			empleado.setPorcentajeBonificacion(porcentaje);;
			return true;
		}
		
		/**
		 * Elimina un empleado buscandolo por su DNI
		 * 
		 * @param dni DNI del empleado
		 * 
		 * @return true Si se ha eliminado con exito o false Si el coche no existe
		 */
		public boolean eliminarPorDni(String dni) {
			Empleado empleado = buscarPorDni(dni);
			if(empleado == null) {
				return false;
			}
			this.lista.remove(empleado);
			return true;
		}
		
		/**
		 * Calcula la suma total de las bonificaciones
		 * 
		 * @return sumaTotal Devuelve la suma total de las bonificaciones de todos los empleados
		 */
		public double calcularGastoBonificaciones() {
			double sumaTotal = 0.0;
			
			for(int i = 0; i<this.lista.size(); i++) {
				Empleado empleado = this.lista.get(i);
				sumaTotal += empleado.calculoBonificacion();
			}
			return sumaTotal;
		}
		
		/**
		 * Lista todos los empleados con un porcentaje de bonificacion de mas del 15%
		 */
		public void listarEmpleadosAltoDesempeno() {
			for(int i = 0; i < this.lista.size(); i++) {
				Empleado empleado = this.lista.get(i);
				if(empleado.getPorcentajeBonificacion() > 15) {
					System.out.println(empleado);
					System.out.println("------------------------------");
				}
			}
		}
	
}
