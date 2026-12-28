package cloud.dpgmedia.endpointTests;

import cloud.dpgmedia.endpointTests.endpoints.WishEndpoint;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EndpointTester {
    public static final String localhost = "http://127.0.0.1:8081";
    private static final long sleepInterval = 1000;
    private static final int maxTryCount = 3;

    static void main(String[] args) {
        System.out.println("Starting tester & setting up client..");

        if (!isServerUp()) {
            System.out.println("Could not connect with Wish-Server");
            return;
        }

        // Testing endpoints
        try {
            WishEndpoint.startTests();
		} catch (Exception e) {
            System.out.println(e.getMessage());
			throw new RuntimeException(e);
		}
    }

    private static boolean isServerUp() {
        System.out.println("Generating http client and server health request..");
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(localhost + "/health")).GET().build();
        HttpResponse<String> response;
        int tryCount = 0;

        do {
            try {
                System.out.println("Try: " + ++tryCount);

                response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() == 200) {
                    System.out.println("Wish server is up.. Start tests..");
                    return true;
                }
                Thread.sleep(sleepInterval);
			} catch (Exception e) {
                System.out.println("Connecting failed..");
			}
        } while (tryCount < maxTryCount);
        return false;
    }

    public static void printEndpointResult(String endpoint, int testsAmount, int testsPassed) {
        String toPrint = "Endpoint " + endpoint + " - " + testsPassed + "/" + testsAmount + " passed. Result: ";
        if (testsPassed == testsAmount)
            System.out.println(toPrint + "PASS");
        else if (testsPassed < testsAmount)
            System.out.println(toPrint + "FAIL");
        else
            System.out.println("ERROR: more tests passed than taken - " + testsPassed + "/" + testsAmount + " ");
    }
}
