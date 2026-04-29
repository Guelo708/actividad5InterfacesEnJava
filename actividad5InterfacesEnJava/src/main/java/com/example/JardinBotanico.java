
package com.example;
public class JardinBotanico implements EspacioCultural {

    @Override

    public void mostrarHorarios() {
        System.out.println("Horario: 9:00 AM - 4:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Requisito: Entrada libre, Presentar documento de identidad.";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: Ver orquideorama y participar en talleres de jardinería.");
    }

}
