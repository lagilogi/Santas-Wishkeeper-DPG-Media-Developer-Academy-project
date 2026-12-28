package cloud.dpgmedia.secondaryAdapter.externalAPI;

import cloud.dpgmedia.secondaryAdapter.customExceptions.ApiException;
import cloud.dpgmedia.primaryAdapter.parser.Parser;
import cloud.dpgmedia.secondaryAdapter.types.OpenMeteoDTO;

import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;

public class OpenMeteoApi implements WeatherAPI {
	private final HttpClient httpClient;
	private final Parser parser;


	public OpenMeteoApi(Parser parser) {
		this.httpClient = HttpClient.newBuilder()
				.connectTimeout(Duration.ofSeconds(5))
				.build();
		this.parser = parser;
	}

	@Override
	public double getTemperature(double latitude, double longitude) throws Exception {

		String WEATHER_API_URL = "https://api.open-meteo.com/v1/forecast";
		String url = WEATHER_API_URL
				+ "?latitude=" + latitude
				+ "&longitude=" + longitude
				+ "&current=temperature_2m";

		try {
			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(url))
					.timeout(Duration.ofSeconds(5))
					.GET()
					.build();

			HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
			if (response.statusCode() != 200) {
				throw new ApiException("Weather API returned status code: " + response.statusCode());
			}

			OpenMeteoDTO weather = parser.parseInput(
					response.body(),
					OpenMeteoDTO.class
			);

			if (weather.getCurrent() == null) {
				throw new ApiException("Weather API response is missing current data");
			}
			else if (weather.getCurrent().getTemperature_2m() == null) {
				throw new ApiException("Weather API response is missing temperature");
			}
			return weather.getCurrent().getTemperature_2m();

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new ApiException("Weather API request was interrupted", e);
		} catch (IOException e) {
			throw new ApiException("Could not reach weather API", e);
		} catch (Exception e) {
			throw new Exception("Couldn't generate http request for API"); // Niet erg netjes..
		}
	}
}
