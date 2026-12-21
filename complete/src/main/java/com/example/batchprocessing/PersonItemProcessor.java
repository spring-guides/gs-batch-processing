package com.example.batchprocessing;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.batch.infrastructure.item.ItemProcessor;

public class PersonItemProcessor implements ItemProcessor<Person, Person> {

	private static final Logger log = LoggerFactory.getLogger(PersonItemProcessor.class);

	@Override
	public Person process(final Person person) {
		final String firstName = person.firstName().toUpperCase(Locale.ROOT);
		final String lastName = person.lastName().toUpperCase(Locale.ROOT);

		final Person transformedPerson = new Person(firstName, lastName);

		log.info("Converting ({}) into ({})", person, transformedPerson);

		return transformedPerson;
	}

}
