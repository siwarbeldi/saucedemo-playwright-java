import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.Config;
import pages.CartNumber;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;

public class SauceDemoPurchaseTest {
    public static void main(String[] args) {
        // 1. Initialisation de la session
        Page page = BrowserFactory.creerSession();

        try {
            // 2. Initialisation des objets de page (POM)
            LoginPage loginPage = new LoginPage(page);
            CartNumber number = new CartNumber(page);
            CartPage cart = new CartPage(page);
            CheckoutPage checkOut = new CheckoutPage(page);

            // 3. Login
            loginPage.openPage(Config.BASE_URL);
            loginPage.login(Config.USERNAME,Config.PASSWORD);
            loginPage.isLoginSuccessful();

            // 4. Ajout d'un produit au panier
            int previousCount = number.getCartItemCount();
            number.addProductToCart("#add-to-cart-sauce-labs-bike-light");
            number.checkIfProductAdded(previousCount);

            // 5. Navigation vers le panier et vérification
            // Note : Attention, si tu as ajouté "Bike Light", vérifie bien ce produit dans le panier
            cart.goToCartAndVerify("text=Sauce Labs Bike Light");

            // 6. Tunnel d'achat (Checkout)
            cart.clickCheckout();
            checkOut.fillOutForm("siwar", "beldi", "1006");
            checkOut.finishOrder();

            System.out.println("✅ Test d'achat complet terminé avec succès !");

        } catch (Exception e) {
            System.err.println("❌ Erreur pendant le test d'achat : " + e.getMessage());
        } finally {
            // 7. Fermeture propre de la session (libère l'IDE et les processus)
            BrowserFactory.fermerSession();
        }
    }
}