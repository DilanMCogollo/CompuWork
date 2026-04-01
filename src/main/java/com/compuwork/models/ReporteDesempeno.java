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

    public int getIdReporte(){ return idReporte; }
    public Empleado getEmpleado(){ return empleado; }
    public LocalDate getFechaReporte(){ return fechaReporte; }
    public double getPuntajeAsistencia(){ return puntajeAsistencia; }
    public double getPuntajeCumplimiento(){ return puntajeCumplimiento; }
    public double getPuntajeCalidad(){ return puntajeCalidad; }
    public String getObservaciones(){ return observaciones; }

    public double calcularPorcentaje(){
        return (puntajeAsistencia * 0.30)+(puntajeCumplimiento * 0.40)+ (puntajeCalidad * 0.30);
    }

    public  String clasificarNivel(){
        double puntaje=calcularPorcentaje();
        if(puntaje>=90) return "Excelente";
        if(puntaje>=70) return "Bueno";
        if(puntaje>=50) return "Regular";
        return "Deficiente";
    }
}
