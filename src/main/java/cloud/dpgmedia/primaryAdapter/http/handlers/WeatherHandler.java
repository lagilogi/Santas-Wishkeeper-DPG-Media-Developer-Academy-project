package cloud.dpgmedia.primaryAdapter.http.handlers;

import cloud.dpgmedia.secondaryAdapter.customExceptions.ApiException;
import cloud.dpgmedia.primaryAdapter.http.util.HttpUtil;
import cloud.dpgmedia.primaryAdapter.types.Response;
import cloud.dpgmedia.secondaryAdapter.externalAPI.WeatherAPI;
import com.sun.net.httpserver.*;
import java.io.*;

public class WeatherHandler implements HttpHandler {
    WeatherAPI weatherAPI;

    public WeatherHandler(WeatherAPI weatherAPI) {
        this.weatherAPI = weatherAPI;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String requestMethod = exchange.getRequestMethod();
        Response response;

        try {
            switch(requestMethod) {
                case "GET":
                    double temp = weatherAPI.getTemperature(90, 0);
                    String message = "Northpole temp: " + temp + " C";
                    response = new Response(200, message);
                    break ;
                default:
                    response = new Response(405, "\nERROR:\nMethod not allowed.\nOnly GET method allowed on /make-wish\n");
            }
		} catch (ApiException e) {
            response = new Response(503, e.getMessage());
        } catch (Exception e) {
            response = new Response(500, e.getMessage());
        }
        HttpUtil.sendResponse(exchange, response.getStatusCode(), response.getMessage());
    }
}
