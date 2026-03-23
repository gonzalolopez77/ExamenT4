package examenProgT4;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Abrimos el scanner
		Scanner scanner = new Scanner(System.in);
		ListadoEmpleados listaEmpleados = new ListadoEmpleados(); 
		int opcion = 0;

		do {
			//Imprimimos el menu
			System.out.println("\n===== GESTIÓN DE EMPLEADOS =====");
			System.out.println("1. Añadir empleado");
			System.out.println("2. Listar empleados");
			System.out.println("3. Buscar empleado por DNI");
			System.out.println("4. Modificar horas extra");
			System.out.println("5. Modificar bonificacion");
			System.out.println("6. Modificar precio hora extra");
			System.out.println("7. Eliminar empleado");
			System.out.println("8. Ver estadísticas");
			System.out.println("9. Salir");
			System.out.print("Elige una opción (1-9): ");
					
			//Leemos la opcion y si pone una letra se cerrara automaticamente
			try {
				//Hacemos parseInt para que no falle el scanner
				opcion = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				opcion = 0; // Forzamos un 0 para que salte el default
			}

			//El switch para las opciones del menu
			switch (opcion) {
				//Caso 1: Añade un nuevo empleado
				case 1:
					System.out.println("\n-- AÑADIR NUEVO EMPLEADO --");
					System.out.print("DNI: ");
					String dni = scanner.nextLine();
					
					System.out.print("Nombre y Apellido: ");
					String nombre = scanner.nextLine();
							
					System.out.print("Precio base por día: ");
					//Hacemos parseDouble para que no falle el scanner
					double salarioBase = Double.parseDouble(scanner.nextLine());
							
					// Validacion del porcentaje 0-30%
						double porcentaje;
						do {
							System.out.print("Porcentaje de bonificacion (0-30%): ");
							//Hacemos parseDouble para que no falle el scanner
							porcentaje = Double.parseDouble(scanner.nextLine());
							if(porcentaje < 0 || porcentaje > 30) {
								System.out.println("¡Error! La bonificacion debe estar entre el 0 y el 30%.");
							}
						} while(porcentaje < 0 || porcentaje > 30);
							
					// Creamos al empleado y lo añadimos a nuestra lista
					Empleado nuevoEmpleado = new Empleado(dni, nombre, salarioBase, porcentaje);
					
					if (listaEmpleados.anadirEmpleado(nuevoEmpleado)) {
						System.out.println("¡Empleado añadido con éxito!");
					} else {
						System.out.println("Error: Ya existe el empleado con dni " + dni);
					}
					break;

					//Caso 2: Lista todos los empleados
					case 2:
						System.out.println("\n-- LISTADO DE EMPLEADOS --");
						listaEmpleados.listarTodos();
						break;

					//Caso 3: Busca empleados por su DNI
					case 3:
						System.out.println("\n-- BUSCAR EMPLEADO --");
						System.out.print("Introduce el DNI a buscar: ");
						String buscarDni = scanner.nextLine();
							
						Empleado empleadoEncontrado = listaEmpleados.buscarPorDni(buscarDni);
							
						//Si encuentra un empleado con ese DNI en la lista, lo imprime
						if (empleadoEncontrado != null) {
							System.out.println("Empleado encontrado:");
							System.out.println(empleadoEncontrado); // Llama al toString() para imprimir con el mismo formato
						//Si no lo encuentra imprime que no hay ninguno con ese DNI
						} else {
							System.out.println("No existe ningun empleado con ese DNI.");
						}
						break;

					//Caso 4: Modifica horas extra
					case 4:
						System.out.println("\n-- MODIFICAR HORAS EXTRA --");
						System.out.print("Introduce el DNI del empleado: ");
						String dniHoras = scanner.nextLine();
							
						System.out.print("Introduce el nuevo numero de horas extras: ");
						//Utilizamos parseDouble para que no falle el scanner
						double nuevasHorasExtra = Double.parseDouble(scanner.nextLine());
						
						//Si el empleado existe y se cambian correctamente las horas extra
						if (listaEmpleados.modificarHorasExtra(dniHoras, nuevasHorasExtra)) {
							System.out.println("Días actualizados correctamente.");
						//Si el empleado no existe
						} else {
							System.out.println("No se pudo modificar. El empleado no existe.");
						}
						break;

					//Caso 5: Modificar Bonificacion
					case 5:
						System.out.println("\n-- MODIFICAR BONIFICACION --");
						System.out.print("Introduce el DNI del empleado: ");
						String dniBon = scanner.nextLine();
							
						// Validacion otra vez del porcentaje
						double nuevaBonificacion;
						do {
							System.out.print("Introduce el nuevo porcentaje (0-30): ");
							//Usamos parseDouble para que no falle el scanner
							nuevaBonificacion = Double.parseDouble(scanner.nextLine());
							if(nuevaBonificacion < 0 || nuevaBonificacion > 30) {
								System.out.println("¡Error! La bonificacion tiene que estar entre 0 y 30%.");
							}
						//Tienes que volver a introducir el porcentaje hasta que sea un valor valido
						} while(nuevaBonificacion < 0 || nuevaBonificacion > 30);
						
						//Si se ha actualizado correctamente
						if (listaEmpleados.modificarBonificacion(dniBon, nuevaBonificacion)) {
							System.out.println("Porcentaje actualizado correctamente.");
						//Si no se ha actualizado correctamente
						} else {
							System.out.println("No se pudo modificar. El empleado no existe.");
						}
						break;

					//Caso 6: Modificar precio hora extra
					case 6:
						System.out.println("\n-- MODIFICAR PRECIO HORA EXTRA --");
						System.out.println("Aviso: Esto cambiará el precio de las horas extra para TODOS los empleado.");
						System.out.print("Introduce el nuevo precio de las horas extra: ");
						double nuevoPrecio = Double.parseDouble(scanner.nextLine());
							
						Empleado.setPrecioHoraExtra(nuevoPrecio); 
						System.out.println("Precio de las horas extra cambiado a " + nuevoPrecio + "€.");
						break;

					//Caso 7: Eliminar empleado
					case 7:
						System.out.println("\n-- ELIMINAR EMPLEADO --");
						System.out.print("Introduce el dni del empleado a eliminar: ");
						String dniEliminar = scanner.nextLine();
							
						System.out.print("¿Estás seguro de que quieres eliminarlo? (S/N): ");
						String confirmacion = scanner.nextLine();
							
						//Segunda comprobacion por si te has equivocado
						if (confirmacion.equalsIgnoreCase("S")) {
							//Elimina al empleado en caso de que exista
							if (listaEmpleados.eliminarPorDni(dniEliminar)) {
								System.out.println("Empleado eliminado.");
							} else {
								System.out.println("Error: El empleado no existe.");
							}
						} else {
							System.out.println("Operación cancelada.");
						}
						break;

					//Caso 8: Ver estadisticas
					case 8:
						System.out.println("\n-- ESTADÍSTICAS DE LA EMPRESA --");
						
						//Ingreso total de recargos
						double totalBonificaciones = listaEmpleados.calcularGastoBonificaciones();
						System.out.println("Ingreso total por bonificaciones: " + totalBonificaciones + "€\n");
							
						//Listado de empleados de alto desempeño
						listaEmpleados.listarEmpleadosAltoDesempeno();
						break;

					//Caso 9: Salir
					case 9:
						System.out.println("\nGracias por usar el sistema. ¡Hasta pronto!");
						break;

					//Si untroduces un valor no valido
					default:
						System.out.println("Opción incorrecta. Por favor, elige un número del 1 al 9.");
				}

			// El bucle se repite hasta que el usuario pulse 9
			} while (opcion != 9);
				
			//Cerramos el scanner
			scanner.close();
		
	}

}
