package pages;

import com.microsoft.playwright.*;

public class InventoryPage {
    private final Page page;
    private final Locator sortList;
    private final Locator priceLocator;

    public InventoryPage(Page page) {
        this.page = page;
        // Correction du sélecteur pour cibler directement le <select>
        this.sortList = page.locator(".product_sort_container");
        this.priceLocator = page.locator(".inventory_item_price");
    }

    public void sortByPriceLowToHigh() {
        // On utilise la valeur 'lohi' qui correspond au HTML du site
        sortList.selectOption("lohi");

        int count = priceLocator.count();
        double previousPrice = 0;

        for (int i = 0; i < count; i++) {
            // .innerText() est parfait ici
            String priceText = priceLocator.nth(i).innerText();
            double currentPrice = Double.parseDouble(priceText.replace("$", ""));

            if (currentPrice < previousPrice) {
                System.out.println("❌ Prices are NOT sorted correctly at index " + i);
                return; // On sort de la méthode si une erreur est trouvée
            }

            previousPrice = currentPrice;

            if (i == count - 1) {
                System.out.println("✅ Prices are correctly sorted Low to High");
            }
        }
    }
}