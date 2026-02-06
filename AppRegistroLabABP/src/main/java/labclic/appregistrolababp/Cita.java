/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labclic.appregistrolababp;
/**
 *
 * @author fl1pc01
 */
public class Cita {
    
    private String cedulaPaciente;
    private String fecha;
    private String hora;

    public Cita(String cedulaPaciente, String fecha, String hora) {
        this.cedulaPaciente = cedulaPaciente;
        this.fecha = fecha;
        this.hora = hora;
    }

    public String getCedulaPaciente() {
        return cedulaPaciente;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return "Cita - Cédula: " + cedulaPaciente + ", Fecha: " + fecha + ", Hora: " + hora;
    }
}
