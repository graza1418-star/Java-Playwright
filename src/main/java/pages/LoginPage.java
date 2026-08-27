package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage {

    private final Locator usernameField = page.getByPlaceholder("Username");
    private final Locator passwordField = page.getByPlaceholder("Password");
    private final Locator loginButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Login"));
    private final Locator errorBox = page.locator("[data-test='error']");

    public LoginPage(Page page) {
        super(page);
    }

    public LoginPage open() {
        page.navigate("https://www.saucedemo.com");
        return this;
    }

    public InventoryPage login(String username, String password) {
        usernameField.fill(username);
        passwordField.fill(password);
        loginButton.click();
        page.waitForURL("https://www.saucedemo.com/inventory.html");
        return new InventoryPage(page);
    }

    public String loginExpectingFailure(String username, String password) {
        usernameField.fill(username);
        passwordField.fill(password);
        loginButton.click();
        return errorBox.innerText();
    }
}
