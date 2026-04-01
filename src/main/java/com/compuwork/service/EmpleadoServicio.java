package com.compuwork.service;

import com.compuwork.models.Empleado;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServicio {
    private final List<Empleado> empleados=new ArrayList<>();

    public List<Empleado> listarEmpleados(){
        return empleados;
    }

    public Optional<Empleado> buscarPorId(int id){
        return empleados.stream().filter(e->e.getIdEmpleado()==id).findFirst();
    }

    public void agregar(Empleado empleado){
        empleado.setIdEmpleado(empleados.size()+1);
        empleados.add(empleado);
    }

    public void eliminar(int id){
        empleados.removeIf(e->e.getIdEmpleado()==id);
    }

    public void actualizar(int id,String nombre,String apellido,String documento){
        buscarPorId(id).ifPresent(e->e.actualizarDatos(nombre,apellido,documento));
    }
}
