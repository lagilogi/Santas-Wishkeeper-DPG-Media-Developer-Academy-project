package cloud.dpgmedia.application;

import cloud.dpgmedia.application.types.Behavior;
import cloud.dpgmedia.application.types.Person;
import cloud.dpgmedia.primaryAdapter.parser.Parser;
import cloud.dpgmedia.primaryAdapter.types.PersonDTO;
import cloud.dpgmedia.secondaryAdapter.database.DataStore;
import java.time.LocalDate;

public class PersonsService {
	private final DataStore dataStore;
	private final Parser parser;

	public PersonsService(DataStore dataStore, Parser parser) {
		this.dataStore = dataStore;
		this.parser = parser;
	}

	public void createPerson(PersonDTO personDTO) throws Exception {
		Person person = new Person(
				personDTO.firstName(),
				personDTO.lastName(),
				personDTO.dateOfBirth(),
				personDTO.behavior(),
				personDTO.latitude(),
				personDTO.longitude(),
				personDTO.wishCount()
		);
		dataStore.storePerson(person);
	}

	public void updatePerson(PersonDTO personDTO) throws Exception {
		Integer id = personDTO.id();

		if (id == null) {
			throw new IllegalArgumentException("Can't update person without id");
		}
		else if (personDTO.firstName() == null
				&& personDTO.lastName() == null
				&& personDTO.dateOfBirth() == null
				&& personDTO.behavior() == null
				&& personDTO.latitude() == null
				&& personDTO.longitude() == null) {
			throw new IllegalArgumentException("At least one field must be provided for update");
		}

		Person foundPerson = dataStore.getPerson(id);
		Person updatedPerson = getUpdatedPerson(personDTO, foundPerson);

		dataStore.updatePerson(id, updatedPerson);
	}

	private Person getUpdatedPerson(PersonDTO personDTO, Person foundPerson) {
		String firstName = personDTO.firstName() != null ? personDTO.firstName() : foundPerson.getFirstName();
		String lastName = personDTO.lastName() != null ? personDTO.lastName() : foundPerson.getLastName();
		LocalDate dateOfBirth = personDTO.dateOfBirth() != null ? personDTO.dateOfBirth() : foundPerson.getDateOfBirth();
		Behavior behavior = personDTO.behavior() != null ? personDTO.behavior() : foundPerson.getBehavior();
		Double latitude = personDTO.latitude() != null ? personDTO.latitude() : foundPerson.getLatitude();
		Double longitude = personDTO.longitude() != null ? personDTO.longitude() : foundPerson.getLongitude();
		Integer wishCount = personDTO.wishCount() != null ? personDTO.wishCount() : foundPerson.getWishCount();

		return new Person(firstName, lastName, dateOfBirth, behavior, latitude, longitude, wishCount);
	}

	public DataStore getDataStore() {
		return dataStore;
	}

	public Parser getParser() {
		return parser;
	}
}