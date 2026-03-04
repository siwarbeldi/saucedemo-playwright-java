import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.Config;
import pages.LoginPage;
import pages.LogoutPage;

public class SauceDemoLogout {
    public static void main(String[] args) {
        // 1. Initialisation de la session via la Factory
        Page page = BrowserFactory.creerSession();

        try {
            LoginPage loginPage = new LoginPage(page);
            LogoutPage logoutPage = new LogoutPage(page);

            // 2. Login
            loginPage.openPage(Config.BASE_URL);
            loginPage.login(Config.USERNAME,Config.PASSWORD);
            loginPage.isLoginSuccessful();

            // 3. Logout
            logoutPage.logout();
            logoutPage.isLogoutSuccessful();

        } catch (Exception e) {
            System.err.println("❌ Le test de déconnexion a échoué : " + e.getMessage());
        } finally {
            // 4. Fermeture obligatoire de la session
            BrowserFactory.fermerSession();
        }
    }
}