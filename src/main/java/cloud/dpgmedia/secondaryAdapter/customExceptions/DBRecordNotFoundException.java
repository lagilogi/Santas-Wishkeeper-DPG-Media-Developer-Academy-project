package cloud.dpgmedia.secondaryAdapter.customExceptions;

import java.sql.SQLException;

public class DBRecordNotFoundException extends SQLException {
	public DBRecordNotFoundException(String message) {
		super(message);
	}
}
