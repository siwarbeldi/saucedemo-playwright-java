package pages;

import com.microsoft.playwright.*;

public class CartPage {
    private final Page page;
    private final Locator buttonCartClick;
    private final Locator checkoutButton;

    public CartPage(Page page) {
        this.page = page;
        this.buttonCartClick = page.locator(".shopping_cart_link");
        this.checkoutButton = page.locator("#checkout");
    }

    public void goToCartAndVerify(String productSelector) {
        buttonCartClick.click();
        if (page.locator(productSelector).isVisible()) {
            System.out.println("Product found in cart");
        }
    }

    public void clickCheckout() {
        checkoutButton.click();
    }
}

