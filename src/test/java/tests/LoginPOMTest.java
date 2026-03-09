package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.LoginPage;

public class LoginPOMTest {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    @BeforeEach
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page); // on instancie le Page Object
    }

    @AfterEach
    void teardown() {
        browser.close();
        playwright.close();
    }

    @Test
    void test_pageLoginChargee() {
        loginPage.navigate();
        loginPage.verifierPageChargee();
        System.out.println("✅ Page login chargée correctement");
    }

    @Test
    void test_loginReussi() {
        loginPage.navigate();
        loginPage.login("tomsmith", "SuperSecretPassword!");
        loginPage.verifierMessageSucces();
        System.out.println("✅ Login réussi");
    }

    @Test
    void test_loginEchoue() {
        loginPage.navigate();
        loginPage.login("mauvaisUser", "mauvaisPassword");
        loginPage.verifierMessageEchec();
        System.out.println("✅ Echec login détecté correctement");
    }
}