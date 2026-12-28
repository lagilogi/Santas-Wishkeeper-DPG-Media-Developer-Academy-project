package cloud.dpgmedia;

import cloud.dpgmedia.application.FulfillmentService;
import cloud.dpgmedia.application.PersonsService;
import cloud.dpgmedia.application.WishesService;
import cloud.dpgmedia.application.types.EuclidaCalculator;
import cloud.dpgmedia.application.types.HashCalculator;
import cloud.dpgmedia.primaryAdapter.http.HttpServerSource;
import cloud.dpgmedia.primaryAdapter.parser.JacksonJsonParser;
import cloud.dpgmedia.primaryAdapter.parser.Parser;
import cloud.dpgmedia.primaryAdapter.types.InputSource;
import cloud.dpgmedia.secondaryAdapter.database.DataStore;
import cloud.dpgmedia.secondaryAdapter.database.PostgresqlDB;
import cloud.dpgmedia.secondaryAdapter.externalAPI.OpenMeteoApi;
import cloud.dpgmedia.secondaryAdapter.externalAPI.WeatherAPI;

public class Main {
	public static void main(String[] args) {
		try {
			System.out.println("\n-- Starting up systems --\n");
			DataStore dataStore = new PostgresqlDB();
			Parser parser = new JacksonJsonParser();

			WishesService wishesService = new WishesService(dataStore, parser);
			PersonsService personsService = new PersonsService(dataStore, parser);
			FulfillmentService fulfillmentService = new FulfillmentService(new EuclidaCalculator(), new HashCalculator(), dataStore, parser);
			WeatherAPI weatherAPI = new OpenMeteoApi(parser);

			InputSource inputSource = new HttpServerSource(wishesService, personsService, fulfillmentService, weatherAPI);

			inputSource.start();
			System.out.println("\n-- All systems online and running --\n");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
