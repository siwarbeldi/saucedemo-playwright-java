package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import factory.Config;

public class LoginPage {
    private final Page page;
    private final Locator usernameField;
    private final Locator passwordField;
    private final Locator loginButton;
    private final Locator pageTitle;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameField = page.locator("#user-name");
        this.passwordField = page.locator("#password");
        this.loginButton = page.locator("#login-button");
        this.pageTitle = page.locator(".title");
        this.errorMessage = page.locator("[data-test='error']");
    }

    public void openPage(String url) {
        page.navigate(url);
    }

    public void login(String username, String password) {
        usernameField.fill(username);
        passwordField.fill(password);
        loginButton.click();
    }

    public void isLoginSuccessful() {
        try {
            PlaywrightAssertions.assertThat(pageTitle).hasText("Products");
            System.out.println("Login successful ✅");
        } catch (Exception e) {
            System.err.println("Login failed ❌");
            throw e;
        }
    }

    public void verifyLoginError(String expectedMessage) {
        try {
            PlaywrightAssertions.assertThat(errorMessage).isVisible();
            PlaywrightAssertions.assertThat(errorMessage).containsText(expectedMessage);
            System.out.println("Error verified ✅");
        } catch (Exception e) {
            System.err.println("Error verification failed ❌");
            throw e;
        }
    }
}