package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.DemoQA;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DemoQATest extends BaseTest {

	@Test(groups = {"demoqa"})
	public void openDemoQAApplication() {
		DemoQA demoQa = new DemoQA(BaseTest.getPage()).open();
		
		assertThat(BaseTest.getPage()).hasURL("https://demoqa.com/");
		assert demoQa.isLoaded() : "DemoQA application not loaded";
	}

	@Test(groups = {"demoqa"})
	public void navigateToTextBox() {
		DemoQA demoQa = new DemoQA(BaseTest.getPage())
				.open()
				.navigateToElements()
				.selectTextBox();
		
		assertThat(BaseTest.getPage()).hasURL("https://demoqa.com/text-box");
	}

	@Test(groups = {"demoqa"})
	public void fillAndSubmitTextBoxForm() {
		DemoQA demoQa = new DemoQA(BaseTest.getPage())
				.open()
				.navigateToElements()
				.selectTextBox()
				.fillTextBoxForm(
						"John Doe",
						"john.doe@example.com",
						"123 Main Street, New York, NY 10001",
						"456 Secondary Avenue, Boston, MA 02101"
				)
				.submitForm();
		
		assert demoQa.isFormSubmitted() : "Form was not submitted successfully";
	}
}
