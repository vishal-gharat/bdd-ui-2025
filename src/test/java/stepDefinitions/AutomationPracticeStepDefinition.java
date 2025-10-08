package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.AutomationPracticePageObjects;
import utils.TestContextSetup;

import java.util.List;

public class AutomationPracticeStepDefinition {
    TestContextSetup testContextSetup;
    public AutomationPracticePageObjects automationPracticePage;
    public List<String> actualOptions;
    public String expectedDDValue = "Option2";
    public String expectedCBValue = "Option2";

    public AutomationPracticeStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup = testContextSetup;
        automationPracticePage = testContextSetup.pageObjectsManager.getAutomationPracticePageObject();
    }

    @Given("User is on automation practice page")
    public void user_is_on_automation_practice_page() {
        automationPracticePage.openHomePage();
    }

    @When("User selects radio option")
    public void user_selects_radio_option() {
        automationPracticePage.clickRadio1();
    }

    @Then("Verify radio button selection is enabled")
    public void verify_radio_button_selection_is_enabled() {
        Assert.assertTrue(automationPracticePage.radioButtonEnabled());
    }

    @Then("Verify other radio buttons are disabled")
    public void verify_other_radio_buttons_are_disabled() {
        Assert.assertFalse(automationPracticePage.radioButtonDisabled());
    }

    @When("User enters {string} in suggestion")
    public void user_enters_in_suggestion(String suggestion) {
        automationPracticePage.enterSuggestion(suggestion);
    }
    @Then("Verify below Options are shown")
    public void verify_below_options_are_shown(List<String> options) {
          actualOptions = automationPracticePage.verifyOptionsAreDisplayed(options);
          testContextSetup.genericUtils.assertSuggestions(actualOptions, options);
          System.out.println("Assertion is passed");
    }

    @When("User selects {string} in dropdown")
    public void user_selects_in_dropdown(String option) {
        String actualDDValue = automationPracticePage.selectDropDownValue(option);
        Assert.assertEquals(actualDDValue, expectedDDValue);
    }

    @When("User selects {string} in checkbox")
    public void user_selects_in_checkbox(String checkBoxValue) {
        String actualCBValue = automationPracticePage.selectCheckboxValue(checkBoxValue);
        Assert.assertEquals(actualCBValue, expectedCBValue);
    }

    @Then("Verify correct options are selected")
    public void verify_correct_options_are_selected() {
        System.out.println("Drop down and checkbox values are matched");
    }

}
