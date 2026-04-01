package com.compuwork.models;

import com.compuwork.models.Empleado;

import java.time.LocalDate;

public class EmpleadoTemporal extends Empleado {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double valorHora;
    private double horaTrabajada;


    public EmpleadoTemporal(int idEmpleado,String nombre,String apellido,String documento,
                            LocalDate fechaInicio,LocalDate fechaFin,double valorHora,double horaTrabajada) {
        super(idEmpleado,nombre,apellido,documento);
        if(fechaFin.isBefore(fechaInicio)){
            throw new IllegalArgumentException("Fecha fin debe ser posterior a inicio");
        }
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.valorHora=valorHora;
        this.horaTrabajada=horaTrabajada;
    }

    @Override
    public double calcularSalario() {
        return valorHora*horaTrabajada;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public double getValorHora() {return valorHora;}

    public double getHoraTrabajada() {return horaTrabajada;}

    public void actualizarTemporal(double valorHora,double horaTrabajada,LocalDate fechaInicio,LocalDate fechaFin){
        if(fechaFin.isBefore(fechaInicio)){
            throw new IllegalArgumentException("Fecha fin debe ser posterior a inicio");
        }
        this.valorHora=valorHora;
        this.horaTrabajada=horaTrabajada;
        this.fechaInicio=fechaInicio;
        this.fechaFin=fechaFin;

    }

}
