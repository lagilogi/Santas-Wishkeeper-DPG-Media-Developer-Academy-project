package cloud.dpgmedia.primaryAdapter.parser;

import cloud.dpgmedia.primaryAdapter.customExceptions.JsonException;

public interface Parser {
	<T> T parseInput(String input, Class <T> type) throws JsonException;
}
