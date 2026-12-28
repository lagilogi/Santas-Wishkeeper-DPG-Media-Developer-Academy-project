package cloud.dpgmedia.primaryAdapter.http.handlers;

import cloud.dpgmedia.application.PersonsService;
import cloud.dpgmedia.primaryAdapter.http.util.HttpUtil;
import cloud.dpgmedia.primaryAdapter.types.PersonDTO;
import cloud.dpgmedia.primaryAdapter.types.Response;
import cloud.dpgmedia.secondaryAdapter.customExceptions.DBRecordNotFoundException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class PersonHandler implements HttpHandler {
    PersonsService personsService;

    public PersonHandler(PersonsService personsService) {
        this.personsService = personsService;
    }

    @Override
    public void handle(HttpExchange exchange) {
        String requestMethod = exchange.getRequestMethod();
        Response response;
        PersonDTO person;

        try {
            switch(requestMethod) {
                case "GET":
                    response = new Response(200, personsService.getDataStore().getPersonOverview());
                    break ;
                case "POST":
                    String personStringBody = parseRequestBodyToString(exchange);
                    person = personsService.getParser().parseInput(personStringBody, PersonDTO.class);
                    personsService.createPerson(person);
                    response = new Response(201, "Person Approved");
                    break ;
                case "PATCH":
                    String personUpdateStringBody = parseRequestBodyToString(exchange);
                    person = personsService.getParser().parseInput(personUpdateStringBody, PersonDTO.class);
                    personsService.updatePerson(person);
                    response = new Response(201, "Person updated");
                    break ;
                default:
                    response = new Response(405, "\nERROR:\nMethod not allowed.\nOnly POST method allowed on /make-person\n");
            }
		} catch (IllegalArgumentException e) {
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
