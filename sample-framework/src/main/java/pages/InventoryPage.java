package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InventoryPage extends BasePage {

    private final Locator title = page.locator(".title");
    private final Locator inventoryItems = page.locator(".inventory_item");

    public InventoryPage(Page page) {
        super(page);
    }

    public String getTitle() { return title.innerText(); }
    public int getItemCount() { return inventoryItems.count(); }
}
