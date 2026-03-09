package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

    private final Page page;

    // 🔒 Les sélecteurs sont privés — personne d'autre n'y touche
    private final String URL = "https://the-internet.herokuapp.com/login";

    public LoginPage(Page page) {
        this.page = page;
    }

    // 🚀 Les actions de la page
    public void navigate() {
        page.navigate(URL);
    }

    public void remplirUsername(String username) {
        page.getByLabel("Username").fill(username);
    }

    public void remplirPassword(String password) {
        page.getByLabel("Password").fill(password);
    }

    public void clickerLogin() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login")).click();
    }

    // 🎯 Action combinée — login complet en une ligne
    public void login(String username, String password) {
        remplirUsername(username);
        remplirPassword(password);
        clickerLogin();
    }

    // ✅ Les assertions de la page
    public void verifierMessageSucces() {
        assertThat(page.getByText("You logged into a secure area!")).isVisible();
    }

    public void verifierMessageEchec() {
        assertThat(page.getByText("Your username is invalid!")).isVisible();
    }

    public void verifierPageChargee() {
        assertThat(page).hasTitle("The Internet");
        assertThat(page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login"))).isVisible();
    }
}