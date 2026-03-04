import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.Config;
import pages.InventoryPage;
import pages.LoginPage;

public class SauceDemoSortTest {
    public static void main(String[] args) {
        Page page = BrowserFactory.creerSession();
        try {
            LoginPage loginPage = new LoginPage(page);
            InventoryPage inventory = new InventoryPage(page);
            loginPage.openPage(Config.BASE_URL);
            loginPage.login(Config.USERNAME,Config.PASSWORD);
            inventory.sortByPriceLowToHigh();

        } finally {
            BrowserFactory.fermerSession();
        }
    }
}