package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ZaraSmokeTests extends BaseTest {

    @Test
    public void zaraHomeLoads() {
        driver.get("https://www.zara.com/hr/");
        dismissOverlaysIfPresent();

        Assert.assertTrue(driver.getCurrentUrl().contains("zara.com/hr"), "Nije otvorena Zara HR.");
        Assert.assertTrue(driver.getTitle() != null && driver.getTitle().length() > 0, "Title je prazan.");
    }

    @Test
    public void zaraWomenPageLoads() {
        driver.get("https://www.zara.com/hr/hr/zene-mkt1000.html");
        dismissOverlaysIfPresent();

        // Stabilno: provjera URL-a + da nije prazna stranica
        Assert.assertTrue(driver.getCurrentUrl().contains("/zene-"), "Women URL nije očekivan.");
        Assert.assertTrue(driver.getPageSource().length() > 2000, "Page source izgleda prekratak (možda nije učitano).");
    }
}
