package cloud.dpgmedia.primaryAdapter.http.handlers;

import cloud.dpgmedia.primaryAdapter.http.util.HttpUtil;
import cloud.dpgmedia.primaryAdapter.types.Response;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HealthHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Response response;

        if ("GET".equals(exchange.getRequestMethod())) {
            response = new Response(200, "OK");
        } else {
            response = new Response(405, "\nERROR:\nMethod not allowed.\nOnly GET method allowed on /health\n");
        }
        HttpUtil.sendResponse(exchange, response.getStatusCode(), response.getMessage());
    }
}
