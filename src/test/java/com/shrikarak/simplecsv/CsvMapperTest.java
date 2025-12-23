package com.shrikarak.simplecsv;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CsvMapperTest {

    @Test
    void testParse() throws Exception {
        String csv = "id,name,email\n" +
                     "1,John Doe,john.doe@example.com\n" +
                     "2,Jane Smith,jane.smith@example.com";

        CsvMapper mapper = new CsvMapper();
        List<Person> people = mapper.parse(csv, Person.class);

        assertNotNull(people);
        assertEquals(2, people.size());

        Person person1 = people.get(0);
        assertEquals(1, person1.getId());
        assertEquals("John Doe", person1.getName());
        assertEquals("john.doe@example.com", person1.getEmail());

        Person person2 = people.get(1);
        assertEquals(2, person2.getId());
        assertEquals("Jane Smith", person2.getName());
        assertEquals("jane.smith@example.com", person2.getEmail());
    }
}
