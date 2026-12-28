package cloud.dpgmedia.application.types;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class HashCalculator {

	public String calculateFinalHash(WorkHeader workHeader) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");

			// First SHA-256: hash the WorkHeader string as UTF-8 bytes
			byte[] initialHash = digest.digest(
					workHeader.toString().getBytes(StandardCharsets.UTF_8)
			);

			// Second SHA-256: hash the raw bytes of the initial hash
			byte[] finalHash = digest.digest(initialHash);

			// Convert the final hash to 64 lowercase hexadecimal characters
			return HexFormat.of().formatHex(finalHash);

		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 is not available", e);
		}
	}

	public boolean isValid(WorkHeader workHeader, String finalHash) {
		BigInteger hashValue = new BigInteger(finalHash, 16);
		BigInteger maxHashValue = new BigInteger(workHeader.maxHash(), 16);

		return hashValue.compareTo(maxHashValue) < 0;
	}


	public FulfillmentRecord findValidNonce(WorkHeader template) {
		long nonce = 0;

		while (true) {
			WorkHeader candidate = new WorkHeader(
					template.datetime(),
					template.maxHash(),
					nonce,
					template.productName(),
					template.latitude(),
					template.longitude()
			);

			String finalHash = calculateFinalHash(candidate);

			if (isValid(candidate, finalHash)) {
				return new FulfillmentRecord(candidate, finalHash);
			}

			if (nonce == Long.MAX_VALUE) {
				throw new IllegalStateException("No valid nonce found");
			}

			nonce++;
		}
	}
}
