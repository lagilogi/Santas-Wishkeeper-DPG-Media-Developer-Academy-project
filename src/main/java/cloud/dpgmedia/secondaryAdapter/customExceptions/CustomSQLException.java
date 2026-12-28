package cloud.dpgmedia.secondaryAdapter.customExceptions;

import java.sql.SQLException;

public class CustomSQLException extends SQLException {
	public CustomSQLException(String message) {
		super(message);
	}
}
