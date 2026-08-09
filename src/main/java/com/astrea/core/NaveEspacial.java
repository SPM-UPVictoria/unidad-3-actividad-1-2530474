package com.astrea.core;

public abstract class NaveEspacial {
    private final String matricula;
    private final String modelo;
    protected double combustible;
    private final double capacidadCombustible;

    public NaveEspacial(String matricula, String modelo, double combustibleInicial,
                        double capacidadCombustible) throws AstreaException {
        if (matricula == null || matricula.isBlank()) {
            throw new AstreaException("La matricula es obligatoria.");
        }
        if (modelo == null || modelo.isBlank()) {
            throw new AstreaException("El modelo es obligatorio.");
        }
        if (combustibleInicial <= 0.0 || capacidadCombustible <= 0.0) {
            throw new AstreaException("Los valores de combustible deben ser estrictamente positivos.");
        }
        if (combustibleInicial > capacidadCombustible) {
            throw new AstreaException("El combustible inicial no puede superar la capacidad maxima.");
        }

        this.matricula = matricula;
        this.modelo = modelo;
        this.combustible = combustibleInicial;
        this.capacidadCombustible = capacidadCombustible;
    }

    public void repostarCombustible(double cantidad) throws AstreaException {
        if (cantidad <= 0.0) {
            throw new AstreaException("La cantidad a repostar debe ser positiva.");
        }
        if (combustible + cantidad > capacidadCombustible) {
            throw new AstreaException("El repostaje excede la capacidad maxima de combustible.");
        }
        combustible += cantidad;
    }

    protected void validarDistancia(double distanciaAniosLuz) throws AstreaException {
        if (distanciaAniosLuz <= 0.0) {
            throw new AstreaException("La distancia debe ser estrictamente positiva.");
        }
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getCapacidadCombustible() {
        return capacidadCombustible;
    }

    public abstract void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException;
}
