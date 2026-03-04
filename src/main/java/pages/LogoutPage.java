package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LogoutPage {
    private final Page page;
    private final Locator menuLogout;
    private final Locator buttonLogout;
    private final Locator message;

    public LogoutPage(Page page) {
        this.page = page;
        this.menuLogout = page.locator("#react-burger-menu-btn");
        this.buttonLogout = page.locator("#logout_sidebar_link");
        this.message = page.locator(".login_credentials");
    }

    // Method to perform logout
    public void logout() {
        menuLogout.click();    // click the menu
        buttonLogout.click();  // click logout
    }

    // Method to check if logout was successful
    public void isLogoutSuccessful() {
        try {
            assertThat(message).containsText("Accepted usernames are:");
            System.out.println("Successful logout ✅");
        } catch (Exception e) {
            System.out.println("Logout failed ❌");
        }
    }
}