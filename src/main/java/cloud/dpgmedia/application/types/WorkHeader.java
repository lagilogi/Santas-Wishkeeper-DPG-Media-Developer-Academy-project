package cloud.dpgmedia.application.types;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record WorkHeader(
		LocalDateTime datetime,
		String maxHash,
		long nonce,
		String productName,
		double latitude,
		double longitude
) {
	private static final DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");

	@Override
	public String toString() {
		return datetime.format(DATETIME_FORMAT)
				+ maxHash
				+ nonce
				+ productName
				+ "latitude:" + latitude
				+ "longitude:" + longitude;
	}
}
