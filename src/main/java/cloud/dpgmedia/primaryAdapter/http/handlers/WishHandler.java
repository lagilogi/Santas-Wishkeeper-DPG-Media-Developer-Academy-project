package cloud.dpgmedia.primaryAdapter.http.handlers;

import cloud.dpgmedia.application.WishesService;
import cloud.dpgmedia.application.customExceptions.WishException;
import cloud.dpgmedia.primaryAdapter.http.util.HttpUtil;
import cloud.dpgmedia.primaryAdapter.types.WishDTO;
import cloud.dpgmedia.primaryAdapter.customExceptions.JsonException;
import cloud.dpgmedia.primaryAdapter.types.Response;
import cloud.dpgmedia.secondaryAdapter.customExceptions.DBRecordNotFoundException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class WishHandler implements HttpHandler {
    WishesService wishesService;

    public WishHandler(WishesService wishesService) {
        this.wishesService = wishesService;
    }

    @Override
    public void handle(HttpExchange exchange) {
        String requestMethod = exchange.getRequestMethod();
        String wishStringBody;
        WishDTO wish;
        Response response;

        try {
            switch(requestMethod) {
                case "GET":
                    response = new Response(200, wishesService.getDataStore().getWishOverview());
                    break ;
                case "POST":
                    wishStringBody = parseRequestBodyToString(exchange);
                    wish = wishesService.getParser().parseInput(wishStringBody, WishDTO.class);
                    wishesService.createWish(wish);
                    response = new Response(201, "Wish Approved");
                    break ;
                case "PATCH":
                    wishStringBody = parseRequestBodyToString(exchange);
                    wish = wishesService.getParser().parseInput(wishStringBody, WishDTO.class);
                    wishesService.updateWish(wish);
                    response = new Response(201, "Wish Approved");
                    break ;
                default:
                    response = new Response(405, "\nERROR:\nMethod not allowed.\nOnly POST method allowed on /make-wish\n");
            }
		} catch (JsonException | WishException e) {
            response = new Response(400, e.getMessage());
        } catch (DBRecordNotFoundException e) {
            response = new Response(404, e.getMessage());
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
