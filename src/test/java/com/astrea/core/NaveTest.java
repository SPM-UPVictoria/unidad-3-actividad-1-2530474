package com.astrea.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class NaveTest {

    @Test
    public void crearNaveCargaCorrectamente() throws AstreaException {
        NaveCarga nave = new NaveCarga("AST-C01", "Titan", 100.0, 150.0, 40.0, 100.0);
        assertEquals("AST-C01", nave.getMatricula());
        assertEquals(100.0, nave.getCombustible(), 0.0001);
    }

    @Test
    public void crearNaveExploracionCorrectamente() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E01", "Odyssey", 100.0, 120.0);
        assertEquals(100.0, nave.getIntegridadEscudo(), 0.0001);
        assertTrue(nave.isHiperviajeListo());
    }

    @Test
    public void repostajeValidoIncrementaCombustible() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E02", "Scout", 60.0, 100.0);
        nave.repostarCombustible(25.0);
        assertEquals(85.0, nave.getCombustible(), 0.0001);
    }

    @Test
    public void naveCargaConsumeUnoPuntoCincoSinSobrecarga() throws AstreaException {
        NaveCarga nave = new NaveCarga("AST-C02", "Atlas", 100.0, 120.0, 50.0, 100.0);
        nave.viajar(10.0);
        assertEquals(85.0, nave.getCombustible(), 0.0001);
    }

    @Test
    public void naveCargaDuplicaConsumoConMasDelCincuentaPorCiento() throws AstreaException {
        NaveCarga nave = new NaveCarga("AST-C03", "Atlas Heavy", 100.0, 120.0, 51.0, 100.0);
        nave.viajar(10.0);
        assertEquals(70.0, nave.getCombustible(), 0.0001);
    }

    @Test
    public void naveExploracionConsumeCeroPuntoOcho() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E03", "Pathfinder", 100.0, 120.0);
        nave.viajar(10.0);
        assertEquals(92.0, nave.getCombustible(), 0.0001);
    }

    @Test
    public void viajeSinCombustibleMantieneEstadoOriginal() throws AstreaException {
        NaveCarga nave = new NaveCarga("AST-C04", "Freighter", 10.0, 100.0, 80.0, 100.0);
        double combustibleAntes = nave.getCombustible();
        try {
            nave.viajar(5.0);
            fail("Se esperaba CombustibleInsuficienteException");
        } catch (CombustibleInsuficienteException e) {
            assertEquals(combustibleAntes, nave.getCombustible(), 0.0001);
        }
    }

    @Test(expected = AstreaException.class)
    public void repostajeNoPuedeExcederCapacidad() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E04", "Scout", 90.0, 100.0);
        nave.repostarCombustible(11.0);
    }

    @Test(expected = AstreaException.class)
    public void constructorRechazaCombustibleMayorQueCapacidad() throws AstreaException {
        new NaveExploracion("AST-E05", "Scout", 101.0, 100.0);
    }

    @Test
    public void hiperviajeNormalConsumeCincuenta() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E06", "Voyager", 100.0, 120.0);
        nave.activarHiperviaje(8.0);
        assertEquals(50.0, nave.getCombustible(), 0.0001);
        assertTrue(nave.isHiperviajeListo());
    }

    @Test
    public void hiperviajeSinCombustibleNoAlteraEstado() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E07", "Voyager", 49.0, 120.0);
        double combustibleAntes = nave.getCombustible();
        try {
            nave.activarHiperviaje(8.0);
            fail("Se esperaba CombustibleInsuficienteException");
        } catch (CombustibleInsuficienteException e) {
            assertEquals(combustibleAntes, nave.getCombustible(), 0.0001);
        }
    }

    @Test
    public void warpExtremoPuedeFallarYDesactivaHiperviaje() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E08", "Experimental", 100.0, 120.0) {
            @Override
            protected boolean fallaNucleoHiperviaje() {
                return true;
            }
        };

        try {
            nave.activarHiperviaje(9.5);
            fail("Se esperaba FallaSistemasException");
        } catch (FallaSistemasException e) {
            assertFalse(nave.isHiperviajeListo());
            assertEquals(50.0, nave.getCombustible(), 0.0001);
        }
    }

    @Test
    public void impactoNoCriticoReduceEscudo() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E09", "Guardian", 100.0, 120.0);
        nave.recibirImpacto(25.0);
        assertEquals(75.0, nave.getIntegridadEscudo(), 0.0001);
    }

    @Test
    public void impactoDestructivoLanzaEscudoCritico() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("AST-E10", "Guardian", 100.0, 120.0);
        try {
            nave.recibirImpacto(100.0);
            fail("Se esperaba EscudoCriticoException");
        } catch (EscudoCriticoException e) {
            assertEquals(0.0, nave.getIntegridadEscudo(), 0.0001);
        }
    }
}
