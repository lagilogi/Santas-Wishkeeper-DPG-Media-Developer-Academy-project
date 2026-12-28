package cloud.dpgmedia.primaryAdapter.types;

import cloud.dpgmedia.application.types.Behavior;
import java.time.LocalDate;

public record PersonDTO(
		Integer id,
		String firstName,
		String lastName,
		LocalDate dateOfBirth,
		Behavior behavior,
		Double latitude,
		Double longitude,
		Integer wishCount
) {}