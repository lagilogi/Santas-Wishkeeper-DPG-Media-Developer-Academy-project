package cloud.dpgmedia.secondaryAdapter.externalAPI;

public interface WeatherAPI {
	double getTemperature(double latitude, double longitude) throws Exception;
}
