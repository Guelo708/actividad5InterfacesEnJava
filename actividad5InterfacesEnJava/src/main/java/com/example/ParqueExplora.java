package com.example;

public class ParqueExplora implements EspacioCultural {

    @Override
    public void mostrarHorarios() {
        System.out.println("Horario: 9:00 AM - 5:00 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Requisito: Entrada general precio  $25000, Estudiantes y adultos mayores $15000.";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: Explorar el acuario, el planetario y participar en talleres de ciencia.");
    }

}
