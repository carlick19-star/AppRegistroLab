/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labclic.appregistrolababp;

/**
 *
 * @author fl1pc01
 */
public class Paciente {
   
    private String nombre;
    private String cedula;
    private int edad;
    private String telefono;

    // Constructor que recibe todos los datos del paciente
    public Paciente(String nombre, String cedula, int edad, String telefono) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.telefono = telefono;
    }

    // Getters para acceder a los datos del paciente
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public int getEdad() {
        return edad;
    }

    public String getTelefono() {
        return telefono;
    }

    // Método para mostrar la información del paciente
    @Override
    public String toString() {
        return "Paciente: " + nombre + ", Cédula: " + cedula + ", Edad: " + edad + ", Teléfono: " + telefono;
    }
}
