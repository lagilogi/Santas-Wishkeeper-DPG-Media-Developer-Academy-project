package cloud.dpgmedia.primaryAdapter.http;

import cloud.dpgmedia.application.FulfillmentService;
import cloud.dpgmedia.application.PersonsService;
import cloud.dpgmedia.application.WishesService;
import cloud.dpgmedia.primaryAdapter.http.handlers.*;
import cloud.dpgmedia.primaryAdapter.types.InputSource;

import java.io.*;
import java.net.*;

import cloud.dpgmedia.secondaryAdapter.externalAPI.WeatherAPI;
import com.sun.net.httpserver.HttpServer;

public class HttpServerSource implements InputSource {
    private final HttpServer server;
    private final int PORT = 8000;

    public HttpServerSource(WishesService wishesService, PersonsService personsService, FulfillmentService fulfillmentService, WeatherAPI weatherAPI) throws IOException {
        try {
            server = HttpServer.create(new InetSocketAddress(PORT), 0);
            server.createContext("/health", new HealthHandler());
            server.createContext("/wish", new WishHandler(wishesService));
            server.createContext("/person", new PersonHandler(personsService));
            server.createContext("/api/northpoleweather", new WeatherHandler(weatherAPI));
            server.createContext("/wish-fulfillments", new FulfillmentHandler(fulfillmentService));
        } catch (Exception e) {
            throw new IOException("Couldn't establish server");
        }
    }

    public void start() {
        server.start();
        System.out.println("HTTP server started! Port " + PORT);
    }

    public void stop() {
        server.stop(0);
        System.out.println("HTTP server stopped!");
    }
}