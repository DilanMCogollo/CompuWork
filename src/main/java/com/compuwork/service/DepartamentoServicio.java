package com.compuwork.service;

import com.compuwork.models.Departamento;
import com.compuwork.models.Empleado;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoServicio {
    private final List<Departamento> departamentos = new ArrayList<>();

    public List<Departamento> listarDepartamentos(){
        return departamentos;
    }

    public Optional<Departamento> buscarPorId(int id){
        return departamentos.stream().filter(d->d.getIdDepartamento()==id).findFirst();
    }

    public void agregar(String nombre,String descripcion){
        departamentos.add(new Departamento(departamentos.size()+1,nombre,descripcion ));
    }

    public void asociarEmpleado(int idDepartamento, Empleado empleado){
        buscarPorId(idDepartamento).ifPresent(depart->depart.asociarEmpleado(empleado));
    }

    public void desasociarEmpleado(int idDepartamento,Empleado empleado){
        buscarPorId(idDepartamento).ifPresent(depart->depart.desasociarEmpleado(empleado));
    }

    public void eliminar(int id){
        departamentos.removeIf(d->d.getIdDepartamento()==id);
    }

    public boolean empleadoYaAsignado(Empleado empleado){
        return departamentos.stream().anyMatch(dep->dep.listarEmpleados().contains(empleado));
    }
}
