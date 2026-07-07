package dev.andrea.persona;

// Importamos las herramientas de JUnit 5 para escribir el test
import org.junit.jupiter.api.Test;
// Importamos Hamcrest para poder usar assertThat + is(...)
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

class PersonaTest {

    @Test
    void shouldReturnName() {

        // 1. Creamos una Persona de prueba con datos inventados
        Persona persona = new Persona("ana", "garcia", "12365784f", 1986);

        // 2. Comprobamos que el nombre que guardó la Persona es el que le pasamos
        assertThat(persona.getNombre(), is("ana"));
    }
}
