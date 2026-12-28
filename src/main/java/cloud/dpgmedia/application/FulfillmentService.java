
package cloud.dpgmedia.application;

import cloud.dpgmedia.application.customExceptions.WishAlreadyFulfilledException;
import cloud.dpgmedia.application.types.EuclidaCalculator;
import cloud.dpgmedia.application.types.FulfillmentRecord;
import cloud.dpgmedia.application.types.HashCalculator;
import cloud.dpgmedia.application.types.Person;
import cloud.dpgmedia.application.types.Wish;
import cloud.dpgmedia.application.types.WishFulfillment;
import cloud.dpgmedia.application.types.WorkHeader;
import cloud.dpgmedia.primaryAdapter.parser.Parser;
import cloud.dpgmedia.secondaryAdapter.database.DataStore;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class FulfillmentService {

	private final EuclidaCalculator euclidaCalculator;
	private final HashCalculator hashCalculator;
	private final DataStore dataStore;
	private final Parser parser;

	public FulfillmentService(
			EuclidaCalculator euclidaCalculator,
			HashCalculator hashCalculator,
			DataStore dataStore,
			Parser parser
	) {
		this.euclidaCalculator = euclidaCalculator;
		this.hashCalculator = hashCalculator;
		this.dataStore = dataStore;
		this.parser = parser;
	}

	public WishFulfillment fulfillWish(Integer wishId) throws Exception {
		// 1. Retrieve the wish
		Wish wish = dataStore.getWish(wishId);
		if (dataStore.isWishFulfilled(wishId)) {
			throw new WishAlreadyFulfilledException(
					"Wish with id " + wishId + " has already been fulfilled"
			);
		}

		// 2. Retrieve the person who owns the wish
		Person person = dataStore.getPerson(wish.getPersonId());

		// 3. Calculate the distance from the North Pole
		double distance = euclidaCalculator.calculateDistance(
				person.getLatitude(),
				person.getLongitude()
		);

		// 4. Calculate the maximum allowed hash
		String maxHash = euclidaCalculator.calculateMaxHash(distance);

		// 5. Create the work header
		// Truncated to microseconds: the header string uses 6 fraction digits and the database stores microseconds,
		// so a stored header reproduces exactly the same hash input.
		WorkHeader header = new WorkHeader(
				LocalDateTime.now().truncatedTo(ChronoUnit.MICROS),
				maxHash,
				0L,
				wish.getProductName(),
				person.getLatitude(),
				person.getLongitude()
		);

		// 6. Find a valid nonce and calculate the final hash
		FulfillmentRecord record = hashCalculator.findValidNonce(header);

		// 7. Create the fulfillment object
		WishFulfillment fulfillment = new WishFulfillment(wishId, record);

		// 8. Save it to the database
		dataStore.saveFulfillment(fulfillment);

		// 9. Return the saved fulfillment
		return fulfillment;
	}

	public DataStore getDataStore() {
		return dataStore;
	}

	public Parser getParser() {
		return parser;
	}
}
