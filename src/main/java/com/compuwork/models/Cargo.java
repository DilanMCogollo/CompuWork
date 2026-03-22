package com.compuwork.models;

public enum Cargo {
    JUNIOR(0.05),
    MID(0.10),
    SENIOR(0.20);

    private final double porcentajeBeneficio;

    Cargo(double porcentaje) {
        this.porcentajeBeneficio = porcentaje;
    }

    public double obTenerPorcentajeBeneficio() {
        return porcentajeBeneficio;
    }
}
