package pages;

import com.microsoft.playwright.*;

public class CartNumber {
    private final Page page;

    public CartNumber(Page page) {
        this.page = page;
    }

    /**
     * Adds a product to the cart by its CSS selector
     * @param productSelector The selector for the add-to-cart button
     */
    public void addProductToCart(String productSelector) {
        page.locator(productSelector).click();
    }

    /**
     * Gets the number of items currently in the cart
     * @return number of items as int
     */
    public int getCartItemCount() {
        String cartText = page.locator(".shopping_cart_link").textContent();
        if (cartText != null && !cartText.isEmpty()) {
            return Integer.parseInt(cartText);
        }
        return 0;
    }

    /**
     * Checks if the product was added successfully
     * @param previousCount The cart count before adding the product
     */
    public void checkIfProductAdded(int previousCount) {
        int currentCount = getCartItemCount();
        if (currentCount == previousCount + 1) {
            System.out.println("The product was successfully added to the cart");
        } else {
            System.out.println("The product was NOT added to the cart");
        }
    }
}