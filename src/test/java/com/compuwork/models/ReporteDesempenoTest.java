package com.compuwork.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ReporteDesempenoTest {

    @Test
    void deberiaCalcularPorcentajeCorrectamente(){
        Empleado emp = new EmpleadoPermanente(
                1,"Juan","Perez","123",
                1000,Cargo.MID, LocalDate.now()
        );

        ReporteDesempeno r = new ReporteDesempeno(
                1, emp, LocalDate.now(),
                "Buen desempeño",
                80, 90, 100
        );

        double resultado = r.calcularPorcentaje();

        assertEquals(90.0, resultado);
    }

    @Test
    void deberiaClasificarNivel(){
        Empleado emp = new EmpleadoPermanente(
                1,"Juan","Perez","123",
                1000,Cargo.MID, LocalDate.now()
        );

        ReporteDesempeno r = new ReporteDesempeno(
                1, emp, LocalDate.now(),
                "Excelente",
                100, 100, 100
        );

        assertEquals("Excelente", r.clasificarNivel());
    }

    @Test
    void noDebePermitirEmpleadoNulo(){
        assertThrows(IllegalArgumentException.class, () -> {
            new ReporteDesempeno(
                    1, null, LocalDate.now(),
                    "Error",
                    80, 80, 80
            );
        });
    }
}