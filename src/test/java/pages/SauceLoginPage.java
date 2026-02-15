package pages;

import core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceLoginPage {
    private final WebDriver driver;
    private final Waits waits;

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public SauceLoginPage(WebDriver driver, Waits waits) {
        this.driver = driver;
        this.waits = waits;
    }

    public SauceLoginPage open() {
        driver.get(SauceUrls.LOGIN);
        return this;
    }

    public void login(String user, String pass) {
        waits.visible(username).clear();
        waits.visible(username).sendKeys(user);

        waits.visible(password).clear();
        waits.visible(password).sendKeys(pass);

        waits.safeClick(loginBtn);
    }

    public boolean isErrorShown() {
        return waits.anyVisible(error);
    }
}
