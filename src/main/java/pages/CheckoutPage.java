package pages;

import com.microsoft.playwright.*;

public class CheckoutPage {
    private final Page page;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator zipCode;
    private final Locator continueButton;
    private final Locator finishButton;

    public CheckoutPage(Page page) {
        this.page = page;
        this.firstName = page.locator("#first-name");
        this.lastName = page.locator("#last-name");
        this.zipCode = page.locator("#postal-code");
        this.continueButton = page.locator("#continue");
        this.finishButton = page.locator("#finish");
    }

    public void fillOutForm(String fName, String lName, String zip) {
        firstName.fill(fName);
        lastName.fill(lName);
        zipCode.fill(zip);
        continueButton.click();
        System.out.println(page.locator("text=Price Total").isVisible() ? "Payment page visible" : "Error: Payment page hidden");
    }

    public void finishOrder() {
        finishButton.click();
        System.out.println(page.locator("text=Thank you for your order!").isVisible() ? "Order complete!" : "Error: Order failed");
    }
}