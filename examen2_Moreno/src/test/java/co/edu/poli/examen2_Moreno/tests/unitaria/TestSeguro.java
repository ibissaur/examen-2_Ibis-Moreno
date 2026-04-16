package co.edu.poli.examen2_Moreno.tests.unitaria;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Moreno.modelo.Asegurado;
import co.edu.poli.examen2_Moreno.modelo.Seguro;
import co.edu.poli.examen2_Moreno.modelo.Seguro_de_Vehiculo;

public class TestSeguro {

    @Test
    void bloquear_cambiaEstadoAFalso() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new Seguro_de_Vehiculo("123", "2025-12-25", true, asegurado, "ABC123");

        String mensaje = s.bloquear();

        assertFalse(s.isEstado());
        assertTrue(mensaje.contains("BLOQUEADO"));
    }

    @Test
    void activar_cambiaEstadoAVerdadero() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new Seguro_de_Vehiculo("123", "2025-12-25", false, asegurado, "ABC123");

        String mensaje = s.activar();

        assertTrue(s.isEstado());
        assertTrue(mensaje.contains("ACTIVADO"));
    }

    @Test
    void getters_retornaValoresCorrectos() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new Seguro_de_Vehiculo("123", "2025-12-25", true, asegurado, "ABC123");

        assertEquals("123", s.getNumero());
        assertEquals("2025-12-25", s.getFechaExp());
        assertTrue(s.isEstado());
        assertEquals(asegurado, s.getAsegurado());
    }

    @Test
    void setters_modificanValores() {
        Asegurado asegurado = new Asegurado("1", "Test");
        Asegurado nuevo = new Asegurado("2", "Nuevo");

        Seguro s = new Seguro_de_Vehiculo("123", "2025-12-25", true, asegurado, "ABC123");

        s.setNumero("999");
        s.setFechaExp("2030-01-01");
        s.setEstado(false);
        s.setAsegurado(nuevo);

        assertEquals("999", s.getNumero());
        assertEquals("2030-01-01", s.getFechaExp());
        assertFalse(s.isEstado());
        assertEquals(nuevo, s.getAsegurado());
    }

    @Test
    void toString_contieneDatos() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new Seguro_de_Vehiculo("123", "2025-12-25", true, asegurado, "ABC123");

        String texto = s.toString();

        assertTrue(texto.contains("123"));
        assertTrue(texto.contains("2025-12-25"));
    }
}