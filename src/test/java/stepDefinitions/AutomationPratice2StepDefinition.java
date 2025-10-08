package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.AutomationPracticePageObjects;
import utils.TestContextSetup;

public class AutomationPratice2StepDefinition {
    TestContextSetup testContextSetup;
    public AutomationPracticePageObjects automationPracticePageObjects;
    public String expectedEmailId = "info@qaclickacademy.com";
    public String expectedAlertMsg;
    public String actualAlertMsg;
    public String userName;
    public String expectedConfirmMsg;
    public String actualConfirmMsg;

    public AutomationPratice2StepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup = testContextSetup;
        automationPracticePageObjects = testContextSetup.pageObjectsManager.getAutomationPracticePageObject();
    }

    @When("User clicks on Open Window button")
    public void user_clicks_on_open_window_button() {
        automationPracticePageObjects.clickOpenWindow();
    }

    @Then("New window is opened")
    public void new_window_is_opened() {
        automationPracticePageObjects.switchToNewWindow();
    }

    @Then("Verify email id and close the new window")
    public void verify_email_id_and_close_the_new_window() {
        String actualEmailId = automationPracticePageObjects.getEmailIdInNewWindow();
        Assert.assertEquals(actualEmailId, expectedEmailId);
        automationPracticePageObjects.closeNewWindow();
    }

    @When("User clicks on open tab button")
    public void user_clicks_on_open_tab_button() {
        automationPracticePageObjects.clickOpenTab();
    }

    @Then("New tab is opened")
    public void new_tab_is_opened() {
        automationPracticePageObjects.switchToNewTab();
    }

    @Then("Verify email id and close the new tab")
    public void verify_email_id_and_close_the_new_tab() {
        String actualEmailId = automationPracticePageObjects.getEmailIdInNewWindow();
        Assert.assertEquals(actualEmailId, expectedEmailId);
        automationPracticePageObjects.closeNewTab();
    }

    @Then("User enters {string} in form")
    public void user_enters_in_form(String username) {
        this.userName = username;
        automationPracticePageObjects.enterUserName(userName);
    }

    @When("Clicks on Alert button")
    public void clicks_on_alert_button() {
        automationPracticePageObjects.clickAlert();
    }

    @Then("Verify alert popup message is shown")
    public void verify_alert_popup_message_is_shown() {
        actualAlertMsg = automationPracticePageObjects.getAlertPopupMessage(userName);
        expectedAlertMsg = "Hello "+userName+", share this practice page and share your knowledge";
        Assert.assertEquals(actualAlertMsg, expectedAlertMsg);
    }

    @Then("Closes the alert popup")
    public void closes_the_alert_popup() {
        automationPracticePageObjects.closeAlertPopup();
    }

    @When("Clicks on Confirm button")
    public void clicks_on_confirm_button() {
        automationPracticePageObjects.clickConfirm();
    }
    @Then("Verify confirm popup message is shown")
    public void verify_confirm_popup_message_is_shown() {
        actualConfirmMsg = automationPracticePageObjects.getConfirmPopupMessage(userName);
        expectedConfirmMsg = "Hello "+userName+", Are you sure you want to confirm?";
        Assert.assertEquals(actualConfirmMsg, expectedConfirmMsg);
    }
    @Then("Closes the confirm popup")
    public void closes_the_confirm_popup() {
        automationPracticePageObjects.cancelConfirmPopup();
    }
}
