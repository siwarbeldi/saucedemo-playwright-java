import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.Config;
import pages.LoginPage;
import pages.CartNumber;

public class SauceDemoCartNumber {
    public static void main(String[] args) {
        Page page = BrowserFactory.creerSession();

        try {
            LoginPage loginPage = new LoginPage(page);
            CartNumber cart = new CartNumber(page);

            // Login
            loginPage.openPage(Config.BASE_URL);
            loginPage.login(Config.USERNAME,Config.PASSWORD);
            loginPage.isLoginSuccessful();

            // Read the current number of items in the cart
            int previousCount = cart.getCartItemCount();

            // Add the backpack to the cart
            cart.addProductToCart("#add-to-cart-sauce-labs-backpack");

            // Check that the cart has been updated correctly
            cart.checkIfProductAdded(previousCount);

        } finally {
            // Utilisation de ta nouvelle méthode de factory pour tout fermer proprement
            BrowserFactory.fermerSession();
        }
    }
}