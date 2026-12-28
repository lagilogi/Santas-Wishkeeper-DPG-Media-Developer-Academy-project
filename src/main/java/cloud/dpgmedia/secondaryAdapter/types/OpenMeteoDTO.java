package cloud.dpgmedia.secondaryAdapter.types;

public class OpenMeteoDTO {
	private Current current;

	public Current getCurrent() {
		return current;
	}

	public void setCurrent(Current current) {
		this.current = current;
	}

	public static class Current {
		private Double temperature_2m;

		public Double getTemperature_2m() {
			return temperature_2m;
		}
		public void setTemperature_2m(double temperature_2m) {
			this.temperature_2m = temperature_2m;
		}
	}
}