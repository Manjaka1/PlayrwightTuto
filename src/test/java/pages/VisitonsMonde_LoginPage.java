package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VisitonsMonde_LoginPage {

    private final Page page;
    private final String URL = "http://localhost:8080/VisitonsMonde_war_exploded/login.jsp";

    public VisitonsMonde_LoginPage(Page page) {
        this.page = page;
    }

    public void navigate() {
        page.navigate(URL);
    }

    public void login(String email, String password) {
        page.locator("#email").fill(email);
        page.locator("#motDePasse").fill(password);
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Se connecter")).click();
    }

    public void verifierConnexionReussie() {
        assertThat(page).hasURL(
                "http://localhost:8080/VisitonsMonde_war_exploded/index.jsp");
    }

    public void verifierConnexionEchouee() {
        assertThat(page.locator(".alert-danger")).isVisible();
    }
}