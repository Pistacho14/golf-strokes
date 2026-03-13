package edu.teamrocket.golfstrokes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para la clase Hole")
class HoleTest {

    // Fixtures
    private Hole hole;
    private Byte holeNumber;
    private Byte holePar;

    @BeforeEach
    @DisplayName("Configurar fixtures antes de cada test")
    void setUp() {
        // Preparar los datos de prueba (fixtures)
        holeNumber = 1;
        holePar = 4;
        hole = new Hole(holeNumber, holePar);
    }

    @Test
    @DisplayName("Constructor: debe crear un Hole con número y par correctos")
    void testConstructor() {
        assertNotNull(hole, "El hole no debe ser nulo");
        assertEquals(holeNumber, hole.getNumber(), "El número del hole debe ser 1");
        assertEquals(holePar, hole.getPar(), "El par del hole debe ser 4");
    }

    @Test
    @DisplayName("getNumber: debe retornar el número del hole")
    void testGetNumber() {
        assertEquals(Byte.valueOf((byte) 1), hole.getNumber());
    }

    @Test
    @DisplayName("getPar: debe retornar el par del hole")
    void testGetPar() {
        assertEquals(Byte.valueOf((byte) 4), hole.getPar());
    }

    @Test
    @DisplayName("setNumber: debe cambiar el número del hole")
    void testSetNumber() {
        Byte newNumber = 5;
        hole.setNumber(newNumber);
        assertEquals(newNumber, hole.getNumber(), "El número del hole debe ser 5 después del cambio");
    }

    @Test
    @DisplayName("setPar: debe cambiar el par del hole")
    void testSetPar() {
        Byte newPar = 3;
        hole.setPar(newPar);
        assertEquals(newPar, hole.getPar(), "El par del hole debe ser 3 después del cambio");
    }

    @Test
    @DisplayName("setNumber y getNumber: debe trabajar correctamente con valores límite")
    void testSetAndGetNumberWithBoundaryValues() {
        // Probar con valor mínimo
        hole.setNumber(Byte.MIN_VALUE);
        assertEquals(Byte.MIN_VALUE, hole.getNumber());

        // Probar con valor máximo
        hole.setNumber(Byte.MAX_VALUE);
        assertEquals(Byte.MAX_VALUE, hole.getNumber());
    }

    @Test
    @DisplayName("setPar y getPar: debe trabajar correctamente con valores límite")
    void testSetAndGetParWithBoundaryValues() {
        // Probar con valor mínimo
        hole.setPar(Byte.MIN_VALUE);
        assertEquals(Byte.MIN_VALUE, hole.getPar());

        // Probar con valor máximo
        hole.setPar(Byte.MAX_VALUE);
        assertEquals(Byte.MAX_VALUE, hole.getPar());
    }

    @Test
    @DisplayName("Múltiples cambios: debe actualizar número y par múltiples veces")
    void testMultipleUpdates() {
        hole.setNumber((byte) 9);
        hole.setPar((byte) 5);
        assertEquals((byte) 9, hole.getNumber());
        assertEquals((byte) 5, hole.getPar());

        hole.setNumber((byte) 10);
        hole.setPar((byte) 4);
        assertEquals((byte) 10, hole.getNumber());
        assertEquals((byte) 4, hole.getPar());
    }

    @Test
    @DisplayName("Null: debe permitir valores null en setNumber")
    void testSetNumberNull() {
        hole.setNumber(null);
        assertNull(hole.getNumber(), "El número del hole debe ser null");
    }

    @Test
    @DisplayName("Null: debe permitir valores null en setPar")
    void testSetParNull() {
        hole.setPar(null);
        assertNull(hole.getPar(), "El par del hole debe ser null");
    }

    @Test
    @DisplayName("Independencia de fixtures: cada test debe tener su propio fixture")
    void testFixtureIndependence1() {
        hole.setNumber((byte) 18);
        assertEquals((byte) 18, hole.getNumber());
    }

    @Test
    @DisplayName("Independencia de fixtures: el segundo test debe tener fixture fresco")
    void testFixtureIndependence2() {
        // Este test debe comenzar con el fixture original (hole = new Hole(1, 4))
        assertEquals((byte) 1, hole.getNumber());
        assertEquals((byte) 4, hole.getPar());
    }
}
