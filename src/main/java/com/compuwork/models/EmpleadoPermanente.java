package com.compuwork.models;

import java.time.LocalDate;

public class EmpleadoPermanente extends Empleado {
    private double salario;
    private Cargo cargo;
    private LocalDate fechaInicio;

    public EmpleadoPermanente(int idEmpleado,String nombre,String apellido,
                              String documento,double salario,Cargo cargo,LocalDate fechaInicio) {
        super(idEmpleado,nombre,apellido,documento);
        if(salario<0){
            throw  new IllegalArgumentException("El salario no puede ser un valor negativo");
        }
        this.salario = salario;
        this.cargo = cargo;
        this.fechaInicio = fechaInicio;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public  LocalDate getFechaInicio() {
        return fechaInicio;
    }
    public double getSalario() { return salario; }

    @Override
    public double calcularSalario(){

        return salario+calcularBeneficios();
    }

    public double calcularBeneficios(){
        return salario*cargo.obTenerPorcentajeBeneficio();
    }

    public void actualizarPermanente(double salario,Cargo cargo,LocalDate fechaInicio){
        this.fechaInicio =fechaInicio ;
        this.salario = salario;
        this.cargo = cargo;
    }
}
