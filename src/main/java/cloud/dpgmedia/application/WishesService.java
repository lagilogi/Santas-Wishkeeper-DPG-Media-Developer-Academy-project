package cloud.dpgmedia.application;

import cloud.dpgmedia.application.customExceptions.WishException;
import cloud.dpgmedia.application.types.Person;
import cloud.dpgmedia.application.types.Wish;
import cloud.dpgmedia.primaryAdapter.parser.Parser;
import cloud.dpgmedia.primaryAdapter.types.WishDTO;
import cloud.dpgmedia.secondaryAdapter.customExceptions.CustomSQLException;
import cloud.dpgmedia.secondaryAdapter.database.DataStore;
import cloud.dpgmedia.application.customExceptions.InvalidWishCountException;

public class WishesService {
	private final DataStore dataStore;
	private final Parser parser;

	public WishesService(DataStore dataStore, Parser parser) {
		this.dataStore = dataStore;
		this.parser = parser;
	}

	public void createWish(WishDTO wishDto) throws Exception {
		if (wishDto.personId() == null)
			throw new WishException("Missing personId");

		try {
			dataStore.startTransaction();
			Person person = dataStore.getPerson(wishDto.personId());
			if (person.getWishCount() >= 3)
				throw new InvalidWishCountException("Person with id " + person.getId() + " already has 3 wishes. Only updates are valid");

			Wish wish = new Wish(wishDto.productName(), wishDto.quantity(), wishDto.personId());

			dataStore.storeWish(wish);
			dataStore.updatePersonWishCount(person.getId());
			dataStore.commitTransaction();
		} catch (Exception e) {
			// Any failure must end the transaction, otherwise the shared connection stays in manual-commit mode
			dataStore.rollbackTransaction();
			throw e;
		}
	}

	public void updateWish(WishDTO wishDTO) throws Exception {

		if (wishDTO.id() == null)
			throw new IllegalArgumentException("Can't update wish without id");
		else if (wishDTO.productName() == null && wishDTO.quantity() == null) {
			throw new IllegalArgumentException("At least one field must be provided for update");
		}

		try {
			Wish foundWish = dataStore.getWish(wishDTO.id());
			Wish updatedWish = getUpdatedWish(wishDTO, foundWish);
			dataStore.updateWish(wishDTO.id(), updatedWish);
		} catch (CustomSQLException e)  {
			throw new CustomSQLException(e.getMessage());
		}
	}

	private Wish getUpdatedWish(WishDTO wishDTO, Wish foundWish) {
		String productName = wishDTO.productName() != null ? wishDTO.productName() : foundWish.getProductName();
		Integer quantity = wishDTO.quantity() != null ? wishDTO.quantity() : foundWish.getQuantity();

		return new Wish(foundWish.getId(), productName, quantity, foundWish.getPersonId());
	}


	public DataStore getDataStore() {
		return dataStore;
	}

	public Parser getParser() {
		return parser;
	}
}
