package cloud.dpgmedia.primaryAdapter.http.util;

import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HttpUtil {
	public static void sendResponse(HttpExchange exchange, int responseCode, String response) {
		String message = response == null ? "Internal server error" : response;
		byte[] responseBytes = message.getBytes(StandardCharsets.UTF_8);

		try {
			exchange.sendResponseHeaders(responseCode, responseBytes.length);
			try (OutputStream outputStream = exchange.getResponseBody()) {
				outputStream.write(responseBytes);
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			exchange.close();
		}
	}
}
