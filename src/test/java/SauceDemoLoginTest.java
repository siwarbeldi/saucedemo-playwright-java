import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.Config;
import pages.LoginPage;

public class SauceDemoLoginTest {
    public static void main(String[] args) {

        // 1. Appeler notre factory pour créer la session
        Page page = BrowserFactory.creerSession();

        try {
            // 2. Préparer la page de login
            LoginPage loginPage = new LoginPage(page);

            // 3. Effectuer le login
            loginPage.openPage(Config.BASE_URL);
            loginPage.login(Config.USERNAME,Config.PASSWORD);

            // 4. Vérification simple
            loginPage.isLoginSuccessful();

        } finally {
            // 5. Fermeture propre via la Factory quoi qu'il arrive
            BrowserFactory.fermerSession();
        }
    }
}