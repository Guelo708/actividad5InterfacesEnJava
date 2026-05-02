
package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorarios() {
        System.out.println("Horario: 10:00 AM - 7:00 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Requisito: Entrada general precio $20.000, Estudiantes y adultos mayores $10.000.";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: Visitar las exposiciones de arte moderno y participar en talleres de pintura.");
    }

}
