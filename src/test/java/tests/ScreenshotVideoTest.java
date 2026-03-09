package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ScreenshotVideoTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeEach
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        // 🎥 Activer l'enregistrement vidéo
        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setRecordVideoDir(Paths.get("videos/"))
                        .setRecordVideoSize(1280, 720)
        );

        page = context.newPage();
    }

    @AfterEach
    void teardown() {
        // ⚠️ Important : fermer le context AVANT le browser pour sauvegarder la vidéo
        page.context().close();
        browser.close();
        playwright.close();
    }

    @Test
    void testAvecScreenshot() {
        page.navigate("https://the-internet.herokuapp.com/login");

        // 📸 Screenshot à un moment précis
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/login-page.png")));

        page.getByLabel("Username").fill("tomsmith");
        page.getByLabel("Password").fill("SuperSecretPassword!");

        // 📸 Screenshot après avoir rempli le formulaire
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/formulaire-rempli.png")));

        page.locator("button[type='submit']").click();

        // 📸 Screenshot après le login
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/apres-login.png")));

        assertThat(page.getByText("You logged into a secure area!")).isVisible();
        System.out.println("✅ Screenshots sauvegardés dans le dossier screenshots/");
    }

    @Test
    void testQuiEchoueAvecScreenshot() {
        page.navigate("https://the-internet.herokuapp.com/login");
        page.getByLabel("Username").fill("mauvaisUser");
        page.getByLabel("Password").fill("mauvaisPassword");
        page.locator("button[type='submit']").click();

        // 📸 Screenshot automatique en cas d'échec
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/echec-login.png")));

        assertThat(page.getByText("You logged into a secure area!")).isVisible();
    }
}