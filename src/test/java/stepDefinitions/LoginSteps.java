package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

import static org.junit.Assert.assertTrue;

public class LoginSteps {
    private final WebDriver driver = Hooks.driver;
    private LoginPage loginPage;

    @Given("saya berada di halaman login")
    public void saya_di_login_page() {
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("saya memasukkan username {string} dan password {string}")
    public void input_credentials(String username, String password) {
        loginPage.fillCredentials(username, password);
    }

    @When("saya klik tombol login")
    public void klik_login() {
        loginPage.submit();
    }

    @Then("saya berhasil login ke halaman dashboard")
    public void berhasil_login() {
        assertTrue("Login tidak berhasil.", loginPage.isLoggedIn());
    }

    @Then("saya melihat pesan error {string}")
    public void melihat_pesan_error(String message) {
        assertTrue("Pesan error tidak sesuai.", loginPage.errorContains(message));
    }
}
