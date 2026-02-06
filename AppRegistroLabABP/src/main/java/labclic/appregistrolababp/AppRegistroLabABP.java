/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package labclic.appregistrolababp;

import java.util.Scanner;
import java.util.ArrayList;

public class AppRegistroLabABP {

    public static ArrayList<Paciente> pacientes = new ArrayList<>();
    public static ArrayList<Cita> citas = new ArrayList<>();
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== LABORATORIO CLÍNICO ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Agendar cita");
            System.out.println("3. Salir");
            System.out.println("4. Ver pacientes registrados");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

            case 1: 
                    String nombre;
                    boolean nombreValido;

            do {
                System.out.print("Ingrese nombre y apellido del paciente: ");
                nombre = sc.nextLine();
                nombreValido = true;

            for (int i = 0; i < nombre.length(); i++) {
            char c = nombre.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
            nombreValido = false;
            break;
        }
    }

    if (!nombreValido) {
        System.out.println("El nombre solo puede contener letras. Intente de nuevo.");
    }

} while (!nombreValido);


                    String cedula;
                    boolean cedulaValida;

                    do {
                        System.out.print("Ingrese cédula del paciente: ");
                        cedula = sc.nextLine();
                        cedulaValida = true;

                        for (int i = 0; i < cedula.length(); i++) {
                            if (!Character.isDigit(cedula.charAt(i))) {
                                cedulaValida = false;
                                break;
                            }
                        }

                        if (!cedulaValida) {
                            System.out.println("Solo se permiten números. Ingrese nuevamente la cédula.");
                        }

                    } while (!cedulaValida);

                    int edad;
                    while (true) {
                        System.out.print("Ingrese edad del paciente: ");
                        try {
                            edad = Integer.parseInt(sc.nextLine());
                            if (edad <= 0) {
                                System.out.println("Edad inválida. Intente de nuevo.");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número válido para la edad.");
                        }
                    }
              
                   String telefono;
                   boolean telefonoValido;

                do {
                System.out.print("Ingrese teléfono del paciente: ");
                telefono = sc.nextLine();
                telefonoValido = true;
                
                for (int i = 0; i < telefono.length(); i++) {
                    if (!Character.isDigit(telefono.charAt(i))) {
                         telefonoValido = false;
                break;
        }
    }

    if (!telefonoValido) {
        System.out.println("El teléfono solo puede contener números. Intente de nuevo.");
                    }

             } 
                while (!telefonoValido);

                    // Crear paciente y agregar al ArrayList
                    Paciente p = new Paciente(nombre, cedula, edad, telefono);
                    pacientes.add(p);

                    System.out.println("Paciente registrado correctamente.\n");
                    break;

                case 2: // Agendar cita
                    if (pacientes.isEmpty()) {
                        System.out.println("No hay pacientes registrados. Registre primero un paciente.\n");
                        break;
                    }

                    String cedulaBuscada;
                    do {
                        System.out.print("Ingrese cédula del paciente para agendar cita: ");
                        cedulaBuscada = sc.nextLine();
                        cedulaValida = true;

                        for (int i = 0; i < cedulaBuscada.length(); i++) {
                            if (!Character.isDigit(cedulaBuscada.charAt(i))) {
                                cedulaValida = false;
                                break;
                            }
                        }

                        if (!cedulaValida) {
                            System.out.println("Solo se permiten números. Intente nuevamente.");
                        }

                    } while (!cedulaValida);

                    boolean existe = false;
                    for (Paciente pa : pacientes) {
                        if (pa.getCedula().equals(cedulaBuscada)) {
                            existe = true;
                            break;
                        }
                    }

                    if (!existe) {
                        System.out.println("Paciente no registrado. No se puede agendar la cita.\n");
                        break;
                    }

                    System.out.print("Ingrese fecha de la cita (dd/mm/yyyy): ");
                    String fecha = sc.nextLine();

                    System.out.print("Ingrese hora de la cita (HH:mm): ");
                    String hora = sc.nextLine(); 

                    // Crear cita
                    Cita c = new Cita(cedulaBuscada, fecha, hora);
                    citas.add(c);

                    System.out.println("Cita agendada correctamente.\n");
                    break; 



                    
                case 3:
                    System.out.println("Saliendo...");
                    break;

                case 4:
                    if (pacientes.isEmpty()) {
        System.out.println("No hay pacientes registrados.\n");
    } else {
        System.out.println("=== PACIENTES REGISTRADOS ===");
        for (Paciente pa : pacientes) {
            System.out.println(pa); // Usa el toString() de Paciente
        }
        System.out.println(); // Salto de línea
    }
    break;
                    
                default:
                    System.out.println("Opción inválida.\n");
            }

        } while (opcion != 3);

        // Mostrar todos los pacientes y citas al salir
        System.out.println("\n=== PACIENTES REGISTRADOS ===");
        for (Paciente pa : pacientes) {
            System.out.println(pa);
        }

        System.out.println("\n=== CITAS AGENDADAS ===");
        for (Cita ci : citas) {
            System.out.println(ci);
        }

        System.out.println("\nSistema finalizado.");
        
    }
}
