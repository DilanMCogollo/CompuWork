package com.compuwork.models;

import java.time.LocalDate;

public class ReporteDesempeno {

    private int idReporte;
    private Empleado empleado;
    private LocalDate fechaReporte;
    private double puntajeAsistencia;
    private double puntajeCumplimiento;
    private double puntajeCalidad;
    private String observaciones;

    public ReporteDesempeno(int idReporte,Empleado empleado,LocalDate fechaReporte,String observaciones,
                            double puntajeAsistencia,double puntajeCumplimiento,double puntajeCalidad){
        if(empleado==null){
            throw new IllegalArgumentException("El empleado no puede ser nulo o vacio");
        }

        this.idReporte=idReporte;
        this.empleado=empleado;
        this.fechaReporte=fechaReporte;
        this.puntajeAsistencia=puntajeAsistencia;
        this.puntajeCumplimiento=puntajeCumplimiento;
        this.puntajeCalidad=puntajeCalidad;
        this.observaciones=observaciones;
    }

    public String generarReporte(){
        double porcentajeResultado=calcularPorcentaje();
        return String.format(
                "Reporte: #%d | Empleado: %s | Puntaje: %.2f | Nivel: %s | observaciones: %s",
                idReporte,empleado.getNombre(),porcentajeResultado,this.clasificarNivel(porcentajeResultado),this.observaciones
        );
    }

    public void exportarReporte(int formatoExporte){
        String contenido=generarReporte();

        switch (formatoExporte){
            case 1:
                System.out.println("Opción escogida PDF previsualización de resultado");
                System.out.println(contenido);
                System.out.println("Reporte exportado a PDF");
                break;
            case 2:
                System.out.println("Opción escogida CSV previsualización de resultado");
                System.out.println(contenido);
                System.out.println("Reporte exportado a CSV");
                break;
        }
    }

    public double calcularPorcentaje(){
        return (puntajeAsistencia * 0.30)+(puntajeCumplimiento * 0.40)+ (puntajeCalidad * 0.30);
    }

    private  String clasificarNivel(double puntaje){
        if(puntaje>=90) return "Excelente";
        if(puntaje>=70) return "Bueno";
        if(puntaje>=50) return "Regular";
        return "Deficiente";
    }
}
