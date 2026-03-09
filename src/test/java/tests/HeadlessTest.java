package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HeadlessTest {

    @Test
    void modeHeaded() {
        long debut = System.currentTimeMillis();

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false) // visible
            );
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com");
            assertThat(page).hasTitle("The Internet");
        }

        long duree = System.currentTimeMillis() - debut;
        System.out.println("⏱️ Headed  : " + duree + " ms");
    }

    @Test
    void modeHeadless() {
        long debut = System.currentTimeMillis();

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true) // invisible
            );
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com");
            assertThat(page).hasTitle("The Internet");
        }

        long duree = System.currentTimeMillis() - debut;
        System.out.println("⏱️ Headless : " + duree + " ms");
    }
}