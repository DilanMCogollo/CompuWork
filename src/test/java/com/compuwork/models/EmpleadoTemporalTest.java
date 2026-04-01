package com.compuwork.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTemporalTest {

    @Test
    void deberiaCalcularSalarioCorrectamente(){
        EmpleadoTemporal emp = new EmpleadoTemporal(
                1,"Ana","Lopez","123",
                LocalDate.now(),
                LocalDate.now().plusDays(5),
                10,
                8
        );

        assertEquals(80, emp.calcularSalario());
    }

    @Test
    void noDebePermitirFechaFinMenor(){
        assertThrows(IllegalArgumentException.class, () -> {
            new EmpleadoTemporal(
                    1,"Ana","Lopez","123",
                    LocalDate.now(),
                    LocalDate.now().minusDays(1),
                    10,
                    8
            );
        });
    }
}