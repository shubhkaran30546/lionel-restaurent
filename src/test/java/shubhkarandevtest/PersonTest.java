package shubhkarandevtest;

import com.shubhkarandev.Person;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Person.
 *
 * Person is a very simple class (just holds an id and a name), so there
 * isn't much behavior to test -- but we still write a few tests to make
 * sure the basics work exactly as expected, and to catch anyone who
 * accidentally breaks the getters or toString() later on.
 */
class PersonTest {

    @Test
    void constructorStoresIdAndName() {
        Person person = new Person(1, "Vernon");

        assertEquals(1, person.getId());
        assertEquals("Vernon", person.getName());
    }

    @Test
    void idOfZeroIsAcceptedAsAValidId() {
        Person person = new Person(0, "Guest Zero");

        assertEquals(0, person.getId());
    }

    @Test
    void negativeIdIsCurrentlyAcceptedWithoutValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person(-1, "Odd Guest");
        });
    }

    @Test
    void twoPeopleWithDifferentNamesButNoEqualsOverrideAreNotEqual() {

        Person personA = new Person(1, "Alice");
        Person personB = new Person(1, "Alice");

        assertTrue(!personA.equals(personB), "Person uses default reference equality");
        assertTrue(personA.equals(personA), "An object is always equal to itself");
    }
}
