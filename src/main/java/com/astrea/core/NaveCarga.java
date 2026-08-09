package com.astrea.core;

public class NaveCarga extends NaveEspacial {
    private double cargaActual;
    private final double cargaMaxima;

    public NaveCarga(String matricula, String modelo, double combustibleInicial,
                     double capacidadCombustible, double cargaActual, double cargaMaxima)
            throws AstreaException {
        super(matricula, modelo, combustibleInicial, capacidadCombustible);
        if (cargaMaxima <= 0.0) {
            throw new AstreaException("La carga maxima debe ser estrictamente positiva.");
        }
        if (cargaActual < 0.0 || cargaActual > cargaMaxima) {
            throw new AstreaException("La carga actual debe estar entre 0 y la carga maxima.");
        }
        this.cargaActual = cargaActual;
        this.cargaMaxima = cargaMaxima;
    }

    @Override
    public void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException {
        validarDistancia(distanciaAniosLuz);

        double consumoPorAnioLuz = cargaActual > (cargaMaxima * 0.50) ? 3.0 : 1.5;
        double consumoTotal = distanciaAniosLuz * consumoPorAnioLuz;

        if (combustible < consumoTotal) {
            throw new CombustibleInsuficienteException(
                    "Combustible insuficiente para completar el viaje de carga.");
        }

        combustible -= consumoTotal;
    }

    public double getCargaActual() {
        return cargaActual;
    }

    public double getCargaMaxima() {
        return cargaMaxima;
    }
}
