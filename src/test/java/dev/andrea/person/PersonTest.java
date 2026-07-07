package dev.andrea.person;

// Import JUnit 5 tools for writing the test
import org.junit.jupiter.api.Test;

// Import Hamcrest so we can use assertThat + is(...)
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

class PersonTest {

    @Test
    void shouldReturnFirstName() {

        // 1. We create a test Person with made-up data
        Person person = new Person("ana", "garcia", "12365784f", 1986);

        // 2. We check that the first name stored by Person is the one we passed
        assertThat(person.getFirstName(), is("ana"));
    }

    @Test
    void shouldReturnLastName() {
        Person person = new Person("ana", "garcia", "12365784f", 1986);
        assertThat(person.getLastName(), is("garcia"));
    }

    @Test
    void shouldReturnDocumentNumber() {
        Person person = new Person("ana", "garcia", "12365784f", 1986);
        assertThat(person.getDocumentNumber(), is("12365784f"));
    }

    @Test
    void shouldReturnBirthYear() {
        Person person = new Person("ana", "garcia", "12365784f", 1986);
        assertThat(person.getBirthYear(), is(1986));
    }

    @Test
    void shouldCalculateAgeFromBirthYear() {
        int currentYear = java.time.LocalDate.now().getYear();
        Person person = new Person("ana", "garcia", "12365784f", 1986);
        assertThat(person.getAge(), is(currentYear - 1986));
    }
}
