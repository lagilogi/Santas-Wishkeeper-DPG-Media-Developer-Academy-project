package cloud.dpgmedia.application.customExceptions;

public class WishAlreadyFulfilledException extends RuntimeException {
	public WishAlreadyFulfilledException(String message) {
		super(message);
	}
}
