package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AssertionsTest {

    @Test
    void testerLesAssertions() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/login");

            // ✅ 1. Vérifier que l'URL est correcte
            assertThat(page).hasURL("https://the-internet.herokuapp.com/login");

            // ✅ 2. Vérifier que le titre de la page est correct
            assertThat(page).hasTitle("The Internet");


            // ✅ 3. Vérifier qu'un élément est visible
            assertThat(page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Login"))).isVisible();

            // --- On se connecte ---
            page.getByLabel("Username").fill("tomsmith");
            page.getByLabel("Password").fill("SuperSecretPassword!");
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Login")).click();

            // ✅ 4. Vérifier que l'URL a changé après login
            assertThat(page).hasURL("https://the-internet.herokuapp.com/secure");

            // ✅ 5. Vérifier qu'un texte est présent sur la page
            assertThat(page.getByText("You logged into a secure area!")).isVisible();

            // ✅ 6. Vérifier qu'un élément contient un texte précis
            assertThat(page.locator("h2")).hasText("Secure Area");

            page.waitForTimeout(3000);
        }
    }
}