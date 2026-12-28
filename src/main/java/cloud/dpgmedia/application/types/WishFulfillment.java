
package cloud.dpgmedia.application.types;

public record WishFulfillment(Integer wishId, FulfillmentRecord fulfillmentRecord) {
	@Override
	public String toString() {
		WorkHeader header = fulfillmentRecord.workHeader();
		return "wish " + wishId
				+ ": santaHash " + fulfillmentRecord.santaHash()
				+ ", maxHash " + header.maxHash()
				+ ", nonce " + header.nonce()
				+ ", product " + header.productName()
				+ ", datetime " + header.datetime()
				+ ", coords " + header.latitude() + "," + header.longitude()
				+ "\n";
	}
}
