package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UltimateQa extends BasePage {

	private static final String AUTOMATION_URL = "https://ultimateqa.com/automation";
	private static final String COMPLICATED_PAGE_URL = "https://ultimateqa.com/complicated-page";
	private static final String LOGIN_SECTION_URL = COMPLICATED_PAGE_URL + "#Login";

	private final Locator pageHeading = page.getByRole(AriaRole.HEADING,
			new Page.GetByRoleOptions().setName("Automation Practice"));
	private final Locator bigPageLink = page.getByRole(AriaRole.LINK,
			new Page.GetByRoleOptions().setName("Big page with many elements"));
	private final Locator fillOutFormsLink= page.getByRole(AriaRole.LINK,
			new Page.GetByRoleOptions().setName("Fill out forms"));
	private final Locator usernames = page.getByPlaceholder("Username");
	private final Locator passwords = page.getByPlaceholder("Password");
	private final Locator loginButtons = page.getByRole(AriaRole.BUTTON,
			new Page.GetByRoleOptions().setName("Login"));
	private final Locator firstFormName = page.locator("input[name='et_pb_contact_name_0']");
	private final Locator firstFormMessage = page.locator("textarea[name='et_pb_contact_message_0']");
	private final Locator secondFormName = page.locator("input[name='et_pb_contact_name_1']");
	private final Locator secondFormMessage = page.locator("textarea[name='et_pb_contact_message_1']");
	private final Locator secondFormCaptcha = page.locator("input[name='et_pb_contact_captcha_1']");
	private final Locator submitButtons = page.getByRole(AriaRole.BUTTON,
			new Page.GetByRoleOptions().setName("Submit"));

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

	public UltimateQa selectFillOutForms() {
		fillOutFormsLink.click();
		page.waitForURL("**/filling-out-forms/");
		return this;
	}

	public UltimateQa fillOutForms(String firstName, String firstMessage,
			String secondName, String secondMessage) {
		firstFormName.fill(firstName);
		firstFormMessage.fill(firstMessage);
		submitButtons.nth(0).click();

		secondFormName.fill(secondName);
		secondFormMessage.fill(secondMessage);
		secondFormCaptcha.fill(String.valueOf(captchaAnswer()));
		submitButtons.nth(1).click();
		return this;
	}

	private int captchaAnswer() {
		String question = secondFormCaptcha.getAttribute("data-first_digit") + " + "
				+ secondFormCaptcha.getAttribute("data-second_digit");
		Matcher matcher = Pattern.compile("(\\d+)\\s*\\+\\s*(\\d+)").matcher(question);
		if (!matcher.find()) {
			throw new IllegalStateException("Unable to read captcha question: " + question);
		}
		return Integer.parseInt(matcher.group(1)) + Integer.parseInt(matcher.group(2));
	}
}
