package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.VisitonsMonde_LoginPage;

public class VisitonsMonde_LoginTest {

    Playwright playwright;
    Browser browser;
    Page page;
    VisitonsMonde_LoginPage loginPage;

    @BeforeEach
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new VisitonsMonde_LoginPage(page);
    }

    @AfterEach
    void teardown() {
        browser.close();
        playwright.close();
    }

    @Test
    void test_loginClient_Reussi() {
        loginPage.navigate();
        loginPage.login("nosy@kate.com", "katenosy");
        loginPage.verifierConnexionReussie();
        System.out.println("✅ Login client réussi");
    }

    @Test
    void test_loginGuide_Reussi() {
        loginPage.navigate();
        loginPage.login("sareraka@paul.com", "Guide123");
        loginPage.verifierConnexionReussie();
        System.out.println("✅ Login guide réussi");
    }

    @Test
    void test_loginAdmin_Reussi() {
        loginPage.navigate();
        loginPage.login("test@visitonsmonde.com", "admin123");
        loginPage.verifierConnexionReussie();
        System.out.println("✅ Login admin réussi");
    }

    @Test
    void test_loginEchoue_MauvaisMotDePasse() {
        loginPage.navigate();
        loginPage.login("nosy@kate.com", "mauvaismdp");
        loginPage.verifierConnexionEchouee();
        System.out.println("✅ Echec login détecté correctement");
    }
}