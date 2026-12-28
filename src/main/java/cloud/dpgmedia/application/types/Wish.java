package cloud.dpgmedia.application.types;

import cloud.dpgmedia.application.customExceptions.WishException;

public class Wish {
    private Integer id;
    private String productName;
    private Integer quantity;
    private Integer personId;

    public Wish(Integer id, String productName, Integer quantity, Integer personId) {
        validateWish(productName, quantity, personId);
        this.id = id;
        this.productName = productName.trim();
        this.quantity = quantity;
        this.personId = personId;
    }

    public Wish(String productName, Integer quantity, Integer personId) {
        this(null, productName, quantity, personId);
    }

    public Integer getId() {
        return this.id;
    }

    public String getProductName() {
        return this.productName;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public Integer getPersonId() {
        return this.personId;
    }

    public String toString() {
        return (id + ": " + productName + ", amount " + quantity + "\n");
    }

    private void validateWish(String productName, Integer quantity, Integer personId) throws WishException {
        if (productName == null || productName.trim().isEmpty())
            throw new WishException("Empty product name not allowed");
        if (!productName.matches("^[a-zA-Z0-9\\-_' ]+$"))
            throw new WishException("Product name can only contain letters, numbers, -, _ and '");
        if (quantity == null || quantity < 1)
            throw new WishException("Invalid quantity. Needs to be 1 or more");
        if (personId == null || personId < 1)
            throw new WishException("Invalid person_id. Needs to be 1 or more");
    }
}
