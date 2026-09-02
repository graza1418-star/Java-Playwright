package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DemoQA extends BasePage {

	private static final String DEMOQA_URL = "https://demoqa.com";
	private static final String ELEMENTS_URL = "https://demoqa.com/elements";
	private static final String TEXT_BOX_URL = "https://demoqa.com/text-box";

	private final Locator elementsSidebarLink = page.locator("//span[contains(text(), 'Elements')]").first();
	private final Locator textBoxLink = page.locator("//span[contains(text(), 'Text Box')]").first();
	private final Locator fullNameInput = page.locator("input[id='userName']");
	private final Locator emailInput = page.locator("input[id='userEmail']");
	private final Locator currentAddressInput = page.locator("textarea[id='currentAddress']");
	private final Locator permanentAddressInput = page.locator("textarea[id='permanentAddress']");
	private final Locator submitButton = page.locator("button:has-text('Submit')");

	public DemoQA(Page page) {
		super(page);
	}

	public DemoQA open() {
		page.navigate(DEMOQA_URL);
		return this;
	}

	public boolean isLoaded() {
		return page.url().contains(DEMOQA_URL);
	}

	public DemoQA navigateToElements() {
		try {
			elementsSidebarLink.click();
			page.waitForURL("**/elements");
		} catch (Exception e) {
			// If sidebar link doesn't work, navigate directly
			page.navigate("https://demoqa.com/elements");
		}
		return this;
	}

	public DemoQA selectTextBox() {
		try {
			textBoxLink.click();
			page.waitForURL("**/text-box");
		} catch (Exception e) {
			// If text box link doesn't work, navigate directly
			page.navigate("https://demoqa.com/text-box");
		}
		return this;
	}

	public DemoQA fillTextBoxForm(String fullName, String email, 
									String currentAddress, String permanentAddress) {
		page.waitForSelector("input[id='userName']");
		fullNameInput.fill(fullName);
		emailInput.fill(email);
		currentAddressInput.fill(currentAddress);
		permanentAddressInput.fill(permanentAddress);
		return this;
	}

	public DemoQA submitForm() {
		submitButton.click();
		return this;
	}

	public boolean isFormSubmitted() {
		return page.locator(".border").isVisible();
	}

	public String getSubmittedData() {
		return page.locator("#output").innerText();
	}
}
