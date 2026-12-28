package cloud.dpgmedia.primaryAdapter.http.handlers;

import cloud.dpgmedia.application.FulfillmentService;
import cloud.dpgmedia.application.customExceptions.WishAlreadyFulfilledException;
import cloud.dpgmedia.application.customExceptions.WishException;
import cloud.dpgmedia.application.types.WishFulfillment;
import cloud.dpgmedia.primaryAdapter.customExceptions.JsonException;
import cloud.dpgmedia.primaryAdapter.http.util.HttpUtil;
import cloud.dpgmedia.primaryAdapter.types.FulfillmentDTO;
import cloud.dpgmedia.primaryAdapter.types.Response;
import cloud.dpgmedia.secondaryAdapter.customExceptions.DBRecordNotFoundException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class FulfillmentHandler implements HttpHandler {
    FulfillmentService fulfillmentService;

    public FulfillmentHandler(FulfillmentService fulfillmentService) {
        this.fulfillmentService = fulfillmentService;
    }

    @Override
    public void handle(HttpExchange exchange) {
        String requestMethod = exchange.getRequestMethod();
        Response response;

        try {
            switch(requestMethod) {
                case "GET":
                    response = new Response(200, fulfillmentService.getDataStore().getFulfillmentOverview());
                    break ;
                case "POST":
                    String fulfillmentStringBody = parseRequestBodyToString(exchange);
                    FulfillmentDTO fulfillmentDTO = fulfillmentService.getParser().parseInput(fulfillmentStringBody, FulfillmentDTO.class);
                    if (fulfillmentDTO == null || fulfillmentDTO.wishId() == null)
                        throw new IllegalArgumentException("Missing wishId");
                    WishFulfillment fulfillment = fulfillmentService.fulfillWish(fulfillmentDTO.wishId());
                    response = new Response(201, "Wish fulfilled\n" + fulfillment);
                    break ;
                default:
                    response = new Response(405, "\nERROR:\nMethod not allowed.\nOnly GET and POST methods allowed on /wish-fulfillments\n");
            }
        } catch (JsonException | WishException | IllegalArgumentException e) {
            response = new Response(400, e.getMessage());
        } catch (DBRecordNotFoundException e) {
            response = new Response(404, e.getMessage());
        } catch (WishAlreadyFulfilledException e) {
            response = new Response(409, e.getMessage());
        } catch (Exception e) {
            response = new Response(500, e.getMessage());
        }
        HttpUtil.sendResponse(exchange, response.getStatusCode(), response.getMessage());
    }

    private String parseRequestBodyToString(HttpExchange exchange) throws IOException {
        if (exchange == null)
            throw new NullPointerException();

        InputStream inputStream = exchange.getRequestBody();
        BufferedReader reader = new BufferedReader((new InputStreamReader(inputStream)));
        return reader.readAllAsString();
    }
}
