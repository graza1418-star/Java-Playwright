package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.UltimateQa;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UltimateQaTest extends BaseTest {

    @Test(groups = {"footOn"})
    public void openComplicatedPage() {
        UltimateQa ultimateQa = new UltimateQa(BaseTest.getPage()).open();

        assertThat(BaseTest.getPage()).hasURL("https://ultimateqa.com/automation/");
        assertThat(BaseTest.getPage().getByRole(
                com.microsoft.playwright.options.AriaRole.HEADING,
                new com.microsoft.playwright.Page.GetByRoleOptions()
                        .setName("Automation Practice"))).isVisible();

        ultimateQa.openBigPage();
        assertThat(BaseTest.getPage()).hasURL("https://ultimateqa.com/complicated-page");
    }

    @Test(groups = {"footOn"})
    public void fillLoginForm() {
        UltimateQa ultimateQa = new UltimateQa(BaseTest.getPage())
                .open()
                .openBigPage()
                .openLoginSection()
                .fillLogin("test-user", "test-password");

        assertThat(BaseTest.getPage()).hasURL("https://ultimateqa.com/complicated-page#Login");
        assertThat(BaseTest.getPage().getByPlaceholder("Username").first())
                .hasValue("test-user");
        assertThat(BaseTest.getPage().getByPlaceholder("Password").first())
                .hasValue("test-password");
    }
    
    @Test(groups = {"footOn"})
    public void fillOutForms() {
        UltimateQa ultimateQa = new UltimateQa(BaseTest.getPage())
                                .open()
                                .selectFillOutForms()
                                .fillOutForms(
                                                "First User",
                                                "First form message",
                                                "Second User",
                                                "Second form message");

    }
}
