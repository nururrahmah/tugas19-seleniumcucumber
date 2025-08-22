package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/login";

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.cssSelector("button[type='submit']");
    private final By successFlash  = By.cssSelector(".flash.success");
    private final By errorFlash    = By.cssSelector(".flash.error");

    public LoginPage(WebDriver driver) { super(driver); }

    public void open() {
        driver.get(URL);
        waitVisible(usernameField);
    }

    public void fillCredentials(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
    }

    public void submit() {
        click(loginButton);
    }

    public boolean isLoggedIn() {
        return isVisible(successFlash, 5);
    }

    private String normalize(String raw) {
        if (raw == null) return "";
        return raw.replace("×", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    public boolean errorContains(String expected) {
        String actual = normalize(waitVisible(errorFlash).getText());
        return actual.contains(expected);
    }

    public boolean successContains(String expected) {
        String actual = normalize(waitVisible(successFlash).getText());
        return actual.contains(expected);
    }
}
