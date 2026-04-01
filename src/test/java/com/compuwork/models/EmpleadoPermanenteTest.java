package com.compuwork.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoPermanenteTest {

    @Test
    void deberiaCalcularSalarioConBeneficios(){
        EmpleadoPermanente emp = new EmpleadoPermanente(
                1,"Juan","Perez","123",
                1000,Cargo.SENIOR, LocalDate.now()
        );

        double salario = emp.calcularSalario();

        assertTrue(salario > 1000);
    }

    @Test
    void noDebePermitirSalarioNegativo(){
        assertThrows(IllegalArgumentException.class, () -> {
            new EmpleadoPermanente(
                    1,"Juan","Perez","123",
                    -100,Cargo.SENIOR, LocalDate.now()
            );
        });
    }
}