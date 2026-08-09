package com.astrea.core;

public class NaveExploracion extends NaveEspacial implements Propulsable, Defendible {
    private double integridadEscudo;
    private boolean hiperviajeListo;

    public NaveExploracion(String matricula, String modelo, double combustibleInicial,
                           double capacidadCombustible) throws AstreaException {
        super(matricula, modelo, combustibleInicial, capacidadCombustible);
        this.integridadEscudo = 100.0;
        this.hiperviajeListo = true;
    }

    @Override
    public void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException {
        validarDistancia(distanciaAniosLuz);
        double consumoTotal = distanciaAniosLuz * 0.8;

        if (combustible < consumoTotal) {
            throw new CombustibleInsuficienteException(
                    "Combustible insuficiente para completar el viaje de exploracion.");
        }

        combustible -= consumoTotal;
    }

    @Override
    public void activarHiperviaje(double factorWarp)
            throws FallaSistemasException, CombustibleInsuficienteException {
        if (combustible < 50.0) {
            throw new CombustibleInsuficienteException(
                    "Se requieren al menos 50 unidades de combustible para el hiperviaje.");
        }

        combustible -= 50.0;

        if (factorWarp > 9.0 && fallaNucleoHiperviaje()) {
            hiperviajeListo = false;
            throw new FallaSistemasException("Falla probabilistica del nucleo FTL en Warp extremo.");
        }

        hiperviajeListo = true;
    }

    @Override
    public void recibirImpacto(double potenciaDano) throws EscudoCriticoException {
        if (integridadEscudo <= 0.0) {
            throw new EscudoCriticoException("No es posible operar con los escudos inhabilitados.");
        }
        if (potenciaDano <= 0.0) {
            return;
        }

        integridadEscudo -= potenciaDano;
        if (integridadEscudo <= 0.0) {
            integridadEscudo = 0.0;
            throw new EscudoCriticoException("La integridad del escudo alcanzo un nivel destructivo.");
        }
    }

    protected boolean fallaNucleoHiperviaje() {
        return Math.random() < 0.30;
    }

    public double getIntegridadEscudo() {
        return integridadEscudo;
    }

    public boolean isHiperviajeListo() {
        return hiperviajeListo;
    }
}
