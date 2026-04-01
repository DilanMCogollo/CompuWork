package com.compuwork.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class DepartamentoTest {

    @Test
    void deberiaAsociarEmpleado(){
        Departamento d = new Departamento(1,"TI","Tecnologia");

        Empleado emp = new EmpleadoPermanente(
                1,"Ana","Lopez","123",
                1000,Cargo.JUNIOR, LocalDate.now()
        );

        d.asociarEmpleado(emp);

        assertTrue(d.listarEmpleados().contains(emp));
    }

    @Test
    void noDebeDuplicarEmpleado(){
        Departamento d = new Departamento(1,"TI","Tecnologia");

        Empleado emp = new EmpleadoPermanente(
                1,"Ana","Lopez","123",
                1000,Cargo.JUNIOR, LocalDate.now()
        );

        d.asociarEmpleado(emp);

        assertThrows(IllegalArgumentException.class, () -> {
            d.asociarEmpleado(emp);
        });
    }

    @Test
    void deberiaDesasociarEmpleado(){
        Departamento d = new Departamento(1,"TI","Tecnologia");

        Empleado emp = new EmpleadoPermanente(
                1,"Ana","Lopez","123",
                1000,Cargo.JUNIOR, LocalDate.now()
        );

        d.asociarEmpleado(emp);
        d.desasociarEmpleado(emp);

        assertFalse(d.listarEmpleados().contains(emp));
    }
}