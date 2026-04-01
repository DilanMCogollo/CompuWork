package com.compuwork.models;

import java.util.LinkedList;

public class Departamento {
    private int idDepartamento;
    private String nombre;
    private String descripcion;
    private LinkedList<Empleado> empleados;

    public Departamento(int  idDepartamento, String nombre, String descripcion) {
        this.idDepartamento=idDepartamento;
        if(nombre ==null){
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
        }
        if(descripcion ==null){
            throw new IllegalArgumentException("La descripción no puede ser nulo o vacio");
        }
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.empleados=new LinkedList<>();
    }

    public int getIdDepartamento() {
        return idDepartamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void asociarEmpleado(Empleado empleado){
        if(empleado!=null){
            if(this.empleados.contains(empleado)){
                throw new IllegalArgumentException("El empleado ya esta asociado al departamento");
            }
            this.empleados.add(empleado);
        }else{
            throw new IllegalArgumentException("El empleado no se puede asociar no puede ser vacio");
        }
    }

    public void desasociarEmpleado(Empleado empleado){
        if(!empleados.contains(empleado)){
            throw new IllegalArgumentException("El empleado no esta asociado al departamento");
        }
        this.empleados.remove(empleado);
    }

    public LinkedList<Empleado> listarEmpleados() {
        return this.empleados;
    }

    public  void actualizar(String nombre, String descripcion){
        this.nombre=nombre;
        this.descripcion=descripcion;
    }
}
