package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FirstTest {

    @Test
    void verifierTitrePage() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://playwright.dev");
            String titre = page.title();
            assertTrue(titre.contains("Playwright"));
            System.out.println("Titre : " + titre);
        }
    }
}
