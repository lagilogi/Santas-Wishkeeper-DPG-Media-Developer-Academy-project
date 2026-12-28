package cloud.dpgmedia.endpointTests.endpoints;

import cloud.dpgmedia.endpointTests.EndpointTester;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WishEndpoint {
	private static int testsAmount = 0;
	private static int testsPassed = 0;
	private static HttpRequest request;
	private static HttpResponse<String> response;
	private static final HttpClient client = HttpClient.newHttpClient();
	private static final String endpoint = "/wish";
	private static final String fullURI = EndpointTester.localhost + endpoint;

	public static void startTests() throws Exception {
		RunGetTests();
		RunPostTests();
		EndpointTester.printEndpointResult(endpoint, testsAmount, testsPassed);
	}

	private static void RunGetTests() throws Exception {
		try {
			testsAmount++;
			request = HttpRequest.newBuilder().uri(URI.create(fullURI)).GET().build();
			response = client.send(request, HttpResponse.BodyHandlers.ofString());
			if (response.statusCode() == 200)
				testsPassed++;
		} catch (Exception e) {
			throw new Exception("Could not connect to /wish endpoint");
		}
	}

	private static void RunPostTests() throws Exception {

		// Valid input
		try {
			testsAmount++;
			String input = "Productname - 5";
			request = HttpRequest.newBuilder().uri(URI.create(fullURI)).POST(HttpRequest.BodyPublishers.ofString(input)).build();
			response = client.send(request, HttpResponse.BodyHandlers.ofString());

			if (response.statusCode() == 200)
				testsPassed++;
		} catch (Exception e) {
			throw new Exception("Could not connect to /wish endpoint");
		}

		// Invalid input, missing quantity
		try {
			testsAmount++;
			String input = "Product name - ";
			request = HttpRequest.newBuilder().uri(URI.create(fullURI)).POST(HttpRequest.BodyPublishers.ofString(input)).build();
			response = client.send(request, HttpResponse.BodyHandlers.ofString());
			if (response.statusCode() == 400)
				testsPassed++;
		} catch (Exception e) {
			throw new Exception("Could not connect to /wish endpoint");
		}

		// Invalid input, missing product name
		try {
			testsAmount++;
			String input = " - 5";
			request = HttpRequest.newBuilder().uri(URI.create(fullURI)).POST(HttpRequest.BodyPublishers.ofString(input)).build();
			response = client.send(request, HttpResponse.BodyHandlers.ofString());
			if (response.statusCode() == 400)
				testsPassed++;
		} catch (Exception e) {
			throw new Exception("Could not connect to /wish endpoint");
		}
	}
}
