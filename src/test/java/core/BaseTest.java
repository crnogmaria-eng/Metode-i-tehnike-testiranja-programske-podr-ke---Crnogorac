package core;

import org.openqa.selenium.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;

public abstract class BaseTest {

    protected WebDriver driver;
    protected Waits waits;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        waits = new Waits(driver, Duration.ofSeconds(25));

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }


    protected void dismissOverlaysIfPresent() {
        String[] possibleTexts = {
                "Prihvaćam", "Prihvati", "Slažem se", "U redu",
                "Accept", "Accept all", "Agree", "OK"
        };

        for (String txt : possibleTexts) {
            try {
                List<WebElement> buttons = driver.findElements(By.xpath(
                        "//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + txt.toLowerCase() + "')]"
                ));
                if (!buttons.isEmpty()) {
                    buttons.get(0).click();
                    break;
                }
            } catch (Exception ignored) {}
        }

        try {
            List<WebElement> closes = driver.findElements(By.cssSelector("button[aria-label*='Close'], button[aria-label*='Zatvori']"));
            if (!closes.isEmpty()) closes.get(0).click();
        } catch (Exception ignored) {}
    }
}
