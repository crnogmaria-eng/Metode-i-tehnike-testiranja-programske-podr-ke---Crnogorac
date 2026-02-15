package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SauceInventoryPage;
import pages.SauceLoginPage;

public class SauceDemoTests extends BaseTest {

    @Test
    public void loginSuccess() {
        SauceLoginPage login = new SauceLoginPage(driver, waits).open();
        login.login("standard_user", "secret_sauce");

        SauceInventoryPage inv = new SauceInventoryPage(driver, waits);
        Assert.assertTrue(inv.isLoaded(), "Inventory stranica se nije učitala nakon login-a.");
        Assert.assertTrue(inv.getTitleText().toLowerCase().contains("products"), "Naslov nije PRODUCTS.");
    }

    @Test
    public void loginFailureShowsError() {
        SauceLoginPage login = new SauceLoginPage(driver, waits).open();
        login.login("standard_user", "krivi_password");

        Assert.assertTrue(login.isErrorShown(), "Error message nije prikazan za krivi login.");
    }

    @Test
    public void addItemToCartShowsBadge() {
        SauceLoginPage login = new SauceLoginPage(driver, waits).open();
        login.login("standard_user", "secret_sauce");

        SauceInventoryPage inv = new SauceInventoryPage(driver, waits);
        inv.addFirstItemToCart();

        Assert.assertTrue(inv.cartBadgeIsOne(), "Cart badge nije 1 nakon dodavanja proizvoda.");
    }
}
