package ar.unrn.tp4.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParticipanteTest {

    @Test
    void creaParticipanteValido() {
        Participante participante = Participante.crear("Ana", "1234-123456", "China");

        assertEquals("Ana", participante.nombre());
        assertEquals("1234-123456", participante.telefono());
        assertEquals("China", participante.region());
    }

    @Test
    void fallaSiNombreEstaVacio() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("", "1234-123456", "China"));

        assertEquals("Debe cargar un nombre", ex.getMessage());
    }

    @Test
    void fallaSiNombreEsNull() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear(null, "1234-123456", "China"));

        assertEquals("Debe cargar un nombre", ex.getMessage());
    }

    @Test
    void fallaSiNombreEsSoloEspacios() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("   ", "1234-123456", "China"));

        assertEquals("Debe cargar un nombre", ex.getMessage());
    }

    @Test
    void fallaSiTelefonoEstaVacio() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("Ana", "", "China"));

        assertEquals("Debe cargar un telefono", ex.getMessage());
    }

    @Test
    void fallaSiTelefonoEsNull() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("Ana", null, "China"));

        assertEquals("Debe cargar un telefono", ex.getMessage());
    }

    @Test
    void fallaSiTelefonoEsSoloEspacios() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("Ana", "   ", "China"));

        assertEquals("Debe cargar un telefono", ex.getMessage());
    }

    @Test
    void fallaSiTelefonoNoCumpleFormato() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("Ana", "123-123456", "China"));

        assertEquals("El telefono debe ingresarse de la siguiente forma: NNNN-NNNNNN", ex.getMessage());
    }

    @Test
    void fallaSiRegionNoEsValida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Participante.crear("Ana", "1234-123456", "Argentina"));

        assertEquals("Region desconocida. Las conocidas son: China, US, Europa", ex.getMessage());
    }

    @Test
    void recortaValoresAlCrear() {
        Participante participante = Participante.crear(" Ana ", "1234-123456", " China ");

        assertEquals("Ana", participante.nombre());
        assertEquals("1234-123456", participante.telefono());
        assertEquals("China", participante.region());
    }
}

