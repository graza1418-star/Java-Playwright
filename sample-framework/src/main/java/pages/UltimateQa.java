package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class UltimateQa extends BasePage {

	private static final String AUTOMATION_URL = "https://ultimateqa.com/automation";
	private static final String COMPLICATED_PAGE_URL = "https://ultimateqa.com/complicated-page";
	private static final String LOGIN_SECTION_URL = COMPLICATED_PAGE_URL + "#Login";

	private final Locator pageHeading = page.getByRole(AriaRole.HEADING,
			new Page.GetByRoleOptions().setName("Automation Practice"));
	private final Locator bigPageLink = page.getByRole(AriaRole.LINK,
			new Page.GetByRoleOptions().setName("Big page with many elements"));
	private final Locator usernames = page.getByPlaceholder("Username");
	private final Locator passwords = page.getByPlaceholder("Password");
	private final Locator loginButtons = page.getByRole(AriaRole.BUTTON,
			new Page.GetByRoleOptions().setName("Login"));

	public UltimateQa(Page page) {
		super(page);
	}

	public UltimateQa open() {
		page.navigate(AUTOMATION_URL);
		return this;
	}

	public boolean isLoaded() {
		return pageHeading.isVisible();
	}

	public UltimateQa openBigPage() {
		bigPageLink.click();
		page.waitForURL(COMPLICATED_PAGE_URL);
		return this;
	}

	public UltimateQa openLoginSection() {
		page.navigate(LOGIN_SECTION_URL);
		return this;
	}

	public UltimateQa fillLogin(String username, String password) {
		return fillLogin(0, username, password);
	}

	public UltimateQa fillLogin(int formIndex, String username, String password) {
		usernames.nth(formIndex).fill(username);
		passwords.nth(formIndex).fill(password);
		return this;
	}

	public UltimateQa submitLogin() {
		return submitLogin(0);
	}

	public UltimateQa submitLogin(int formIndex) {
		loginButtons.nth(formIndex).click();
		return this;
	}
}
