package com.compuwork.models;

public abstract class Empleado {

    protected int idEmpleado;
    protected String nombre;
    protected String apellido;
    protected String documento;


    public Empleado(int idEmpleado, String nombre, String apellido, String documento) {
        if(nombre==null){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(apellido==null){
            throw new IllegalArgumentException("El apellido no puede estar vacio");
        }
        if(documento==null){
            throw new IllegalArgumentException("El documento no puede estar vacio");
        }
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public String getDocumento() {
        return documento;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public abstract double calcularSalario();

    public void actualizarDatos(String nuevoNombre,String nuevoApellido,String nuevoDocumento){
        if(nuevoNombre==null){
            throw  new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(nuevoApellido==null){
            throw new IllegalArgumentException("El apellido no puede estar vacio");
        }
        if(nuevoDocumento==null){
            throw new IllegalArgumentException("El documento no puede estar vacio");
        }
        this.nombre = nuevoNombre;
        this.apellido = nuevoApellido;
        this.documento = nuevoDocumento;
    }
}
