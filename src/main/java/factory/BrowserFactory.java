package factory;

import com.microsoft.playwright.*;

public class BrowserFactory {
    // Variables statiques pour garder la session active
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;

    /**
     * Crée et initialise une nouvelle session de navigation
     * @return un objet Page prêt à l'emploi
     */
    public static Page creerSession() {
        // 1. Initialise le moteur Playwright
        playwright = Playwright.create();

        // 2. Lance le navigateur (Chromium par défaut)
        // setHeadless(false) permet de voir l'exécution à l'écran
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(500)); // Optionnel : ralentit un peu pour mieux voir

        // 3. Crée un contexte de navigation (comme une fenêtre de navigation privée)
        context = browser.newContext();

        // 4. Ouvre une nouvelle page
        return context.newPage();
    }

    /**
     * Ferme proprement toutes les ressources Playwright
     * Cette méthode arrête les processus en arrière-plan et libère l'IDE
     */
    public static void fermerSession() {
        try {
            if (context != null) {
                context.close();
            }
            if (browser != null) {
                browser.close();
            }
            if (playwright != null) {
                playwright.close();
            }
            System.out.println("✅ Ressources Playwright libérées avec succès.");
        } catch (Exception e) {
            System.err.println("⚠️ Erreur lors de la fermeture de la session : " + e.getMessage());
        }
    }
}