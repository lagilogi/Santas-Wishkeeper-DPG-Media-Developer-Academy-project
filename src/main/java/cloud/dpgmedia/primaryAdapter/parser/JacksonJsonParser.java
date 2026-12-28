package cloud.dpgmedia.primaryAdapter.parser;

import cloud.dpgmedia.primaryAdapter.customExceptions.JsonException;
import tools.jackson.databind.ObjectMapper;

public class JacksonJsonParser implements Parser {
	private final ObjectMapper objectmapper;

	public JacksonJsonParser() {
		objectmapper = new ObjectMapper();
	}

	public <T> T parseInput(String input, Class <T> type) {
		try {
			return objectmapper.readValue(input, type);
		} catch (Exception e) {
			String errorMsg = "Couldn't parse json";
			System.out.println(errorMsg + e.getMessage());
			throw new JsonException(errorMsg);
		}
	}

}