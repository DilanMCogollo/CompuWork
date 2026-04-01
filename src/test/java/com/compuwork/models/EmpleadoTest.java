package com.compuwork.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    @Test
    void deberiaActualizarDatosCorrectamente(){
        Empleado emp = new EmpleadoPermanente(
                1,"Juan","Perez","123",
                1000,Cargo.MID, LocalDate.now()
        );

        emp.actualizarDatos("Pedro","Gomez","999");

        assertEquals("Pedro", emp.getNombre());
        assertEquals("Gomez", emp.getApellido());
        assertEquals("999", emp.getDocumento());
    }

    @Test
    void noDebePermitirNombreNulo(){
        Empleado emp = new EmpleadoPermanente(
                1,"Juan","Perez","123",
                1000,Cargo.MID, LocalDate.now()
        );

        assertThrows(IllegalArgumentException.class, () -> {
            emp.actualizarDatos(null,"Gomez","999");
        });
    }
}