package co.edu.poli.examen2_Moreno.tests.integracion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Moreno.modelo.Asegurado;
import co.edu.poli.examen2_Moreno.modelo.Seguro;
import co.edu.poli.examen2_Moreno.modelo.Seguro_de_Vehiculo;
import co.edu.poli.examen2_Moreno.modelo.Seguro_de_Vida;

import co.edu.poli.examen2_Moreno.servicios.DAOSeguro;

public class TestDAOSeguro {

    DAOSeguro dao = new DAOSeguro();

    @Test
    void create_vehiculo_y_readone() throws Exception {

        Asegurado asegurado = new Asegurado("A001", "Test");

        Seguro_de_Vehiculo vehiculo = new Seguro_de_Vehiculo(
                "999001",
                "2025-12-25",
                true,
                asegurado,
                "ABC123"
        );

        String result = dao.create(vehiculo);

        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("999001");

        assertNotNull(s);
        assertTrue(s instanceof Seguro_de_Vehiculo);

        Seguro_de_Vehiculo v = (Seguro_de_Vehiculo) s;
        assertEquals("ABC123", v.getPlaca());
    }

    @Test
    void create_vida_y_readone() throws Exception {

        Asegurado asegurado = new Asegurado("A001", "Test");

        Seguro_de_Vida vida = new Seguro_de_Vida(
                "999002",
                "2025-12-25",
                true,
                asegurado,
                10000.0
        );

        String result = dao.create(vida);

        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("999002");

        assertNotNull(s);
        assertTrue(s instanceof Seguro_de_Vida);

        Seguro_de_Vida v = (Seguro_de_Vida) s;
        assertEquals(10000.0, v.getMontoCobertura());
    }

    @Test
    void readone_noExiste() throws Exception {

        Seguro s = dao.readone("000000");

        assertNull(s);
    }
}