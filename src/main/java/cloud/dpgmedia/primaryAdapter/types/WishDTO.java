package cloud.dpgmedia.primaryAdapter.types;

public record WishDTO(
		Integer id,
		String productName,
		Integer quantity,
		Integer personId
) {}