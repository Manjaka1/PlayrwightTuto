package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OrganisationTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeEach
    void setup() {
        // S'exécute AVANT chaque test
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        System.out.println("🚀 Navigateur ouvert");
    }

    @AfterEach
    void teardown() {
        // S'exécute APRÈS chaque test
        browser.close();
        playwright.close();
        System.out.println("🛑 Navigateur fermé");
    }

    @Test
    void test1_verifierPageLogin() {
        page.navigate("https://the-internet.herokuapp.com/login");
        assertThat(page).hasTitle("The Internet");
        assertThat(page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login"))).isVisible();
        System.out.println("✅ Test 1 passé");
    }

    @Test
    void test2_loginReussi() {
        page.navigate("https://the-internet.herokuapp.com/login");
        page.getByLabel("Username").fill("tomsmith");
        page.getByLabel("Password").fill("SuperSecretPassword!");
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login")).click();
        assertThat(page.getByText("You logged into a secure area!")).isVisible();
        System.out.println("✅ Test 2 passé");
    }

    @Test
    void test3_loginEchoue() {
        page.navigate("https://the-internet.herokuapp.com/login");
        page.getByLabel("Username").fill("mauvaisUser");
        page.getByLabel("Password").fill("mauvaisPassword");
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login")).click();
        assertThat(page.getByText("Your username is invalid!")).isVisible();
        System.out.println("✅ Test 3 passé");
    }
}