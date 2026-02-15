package pages;

import core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceInventoryPage {
    private final WebDriver driver;
    private final Waits waits;

    private final By title = By.cssSelector("[data-test='title']");
    private final By firstAddToCart = By.cssSelector(".inventory_item button.btn_inventory");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");

    public SauceInventoryPage(WebDriver driver, Waits waits) {
        this.driver = driver;
        this.waits = waits;
    }

    public boolean isLoaded() {
        return waits.anyVisible(title);
    }

    public String getTitleText() {
        return waits.visible(title).getText().trim();
    }

    public void addFirstItemToCart() {
        waits.safeClick(firstAddToCart);
    }

    public boolean cartBadgeIsOne() {
        return waits.anyVisible(cartBadge) && waits.visible(cartBadge).getText().trim().equals("1");
    }
}
