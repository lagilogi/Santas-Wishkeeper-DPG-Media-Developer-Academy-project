//package cloud.dpgmedia.secondaryAdapter.database;
//
//import cloud.dpgmedia.application.types.Person;
//import cloud.dpgmedia.application.types.Wish;
//import cloud.dpgmedia.secondaryAdapter.customExceptions.DBRecordNotFoundException;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class InMemory implements DataStore{
//	private final List<Wish> wishes;
//	private final List<Person> persons;
//	private int wishIndex = 1;
//	private int personIndex = 1;
//
//	public InMemory() {
//		wishes = new ArrayList<>();
//		persons = new ArrayList<>();
//	}
//
//	public void storeWish(Wish wish) {
//		Wish newWish = new Wish(wishIndex++, wish.productName(), wish.quantity(), wish.personId());
//		wishes.add(newWish);
//	}
//
//	public String getWishOverview() {
//		if (wishes.isEmpty())
//			return "Wishes list is empty!";
//		else {
//			StringBuilder response = new StringBuilder();
//			for (Wish wish : wishes) {
//				response.append(wish.toString());
//			}
//			response.append("\n");
//			return response.toString();
//		}
//	}
//
//	public void storePerson(Person person) {
//		Person newPerson = new Person(personIndex++,
//				person.getFirstName(),
//				person.getLastName(),
//				person.getDateOfBirth(),
//				person.getBehavior(),
//				person.getLatitude(),
//				person.getLongitude());
//		persons.add(newPerson);
//	}
//
//	public Person getPerson(Integer id) throws DBRecordNotFoundException {
//		for (Person person : persons) {
//			if (person.getId().equals(id)) {
//				return person;
//			}
//		}
//		throw new DBRecordNotFoundException("Person with id " + id + " was not found");
//	}
//
//	public void updatePerson(Integer id, Person person) {
//		// NEEDS IMPLEMENTATION
//	}
//
//	public String getPersonOverview() {
//		if (persons.isEmpty())
//			return "Persons list is empty!";
//		else {
//			StringBuilder response = new StringBuilder();
//			for (Person person : persons) {
//				response.append(person.toString());
//			}
//			response.append("\n");
//			return response.toString();
//		}
//	}
//}
