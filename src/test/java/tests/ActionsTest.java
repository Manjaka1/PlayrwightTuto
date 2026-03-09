package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class ActionsTest {

    @Test
    void testerLesActions() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false) // on voit le navigateur
            );
            Page page = browser.newPage();

            // 1. Naviguer vers une URL
            page.navigate("https://the-internet.herokuapp.com/login");

            // 2. Remplir un champ texte
            page.getByLabel("Username").fill("tomsmith");
            page.getByLabel("Password").fill("SuperSecretPassword!");

            // 3. Cliquer sur un bouton
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

            // 4. Vérifier qu'un texte est présent
            System.out.println("Message : " + page.getByText("You logged into a secure area!").textContent());

            // 5. Pause pour voir le résultat (2 secondes)
            page.waitForTimeout(2000);
        }
    }
}