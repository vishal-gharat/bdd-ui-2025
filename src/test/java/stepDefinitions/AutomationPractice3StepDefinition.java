package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AutomationPracticePageObjects;
import utils.TestContextSetup;

public class AutomationPractice3StepDefinition {
    TestContextSetup testContextSetup;
    public AutomationPracticePageObjects automationPracticePageObjects;

    public AutomationPractice3StepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup = testContextSetup;
        automationPracticePageObjects = testContextSetup.pageObjectsManager.getAutomationPracticePageObject();
    }

    @When("User scrolls to Web Table Example")
    public void user_scrolls_to_web_table_example() {
        automationPracticePageObjects.scrollToWebTableExample();
    }
    @Then("Verify courses are displayed based on price")
    public void verify_courses_are_displayed_based_on(String price) {
        automationPracticePageObjects.getCoursesForPrice(price);
    }
    @Then("Verify course instructor is displayed based on price")
    public void verify_course_instructor_is_displayed_based_on(String price) {
        automationPracticePageObjects.getInstructorForCourse(price);
    }
}
