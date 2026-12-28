
package cloud.dpgmedia.application.types;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class EuclidaCalculator {

	private static final double EARTH_RADIUS_KM = 6371.0;
	private static final double NORTH_POLE_LATITUDE = 90.0;
	private static final double NORTH_POLE_LONGITUDE = 0.0;

	private static final BigInteger START_TOLERANCE = new BigInteger("0000ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff", 16);

	public double calculateDistance(double latitude, double longitude) {
		double lat1 = Math.toRadians(NORTH_POLE_LATITUDE);
		double lat2 = Math.toRadians(latitude);

		double deltaLat = lat2 - lat1;
		double deltaLon = Math.toRadians(
				longitude - NORTH_POLE_LONGITUDE
		);

		double a = Math.pow(Math.sin(deltaLat / 2), 2)
				+ Math.cos(lat1) * Math.cos(lat2)
				* Math.pow(Math.sin(deltaLon / 2), 2);

		// Protect against floating-point rounding errors.
		a = Math.max(0.0, Math.min(1.0, a));

		double c = 2 * Math.atan2(
				Math.sqrt(a),
				Math.sqrt(1 - a)
		);

		return EARTH_RADIUS_KM * c;
	}


	public String calculateMaxHash(double distanceKm) {
		if (!Double.isFinite(distanceKm) || distanceKm < 0) {
			throw new IllegalArgumentException("Distance must be a finite, non-negative number");
		}

		// The tolerance halves every 2500 km, continuously and without an upper distance limit.
		double factor = Math.pow(2.0, -distanceKm / 2500.0);

		BigInteger tolerance = new BigDecimal(START_TOLERANCE)
				.multiply(BigDecimal.valueOf(factor))
				.setScale(0, RoundingMode.DOWN)
				.toBigIntegerExact();

		return String.format("%064x", tolerance);
	}
}