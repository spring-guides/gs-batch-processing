package com.example.batchprocessing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.util.DefaultLocale;

class PersonItemProcessorTest {

    @Test
    @DefaultLocale("tr-TR")
    void uppercasesBothNamesIndependentlyOfDefaultLocale() {
        PersonItemProcessor processor = new PersonItemProcessor();

        Person result = processor.process(new Person("Jill", "Smith"));

        Assertions.assertEquals(new Person("JILL", "SMITH"), result);
    }
}
