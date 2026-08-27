package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.nio.file.Paths;

public abstract class BasePage {

    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void click(Locator locator) { locator.click(); }
    public void fill(Locator locator, String text) { locator.fill(text); }
    public String getText(Locator locator) { return locator.innerText(); }
    public boolean isVisible(Locator locator) { return locator.isVisible(); }

    public void takeScreenshot(String name) {
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/" + name + ".png")));
    }
}
