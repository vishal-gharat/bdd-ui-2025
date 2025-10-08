Feature: Automation practice examples 2

  Background:
    Given User is on automation practice page

  @AutomationPracticeDone
  Scenario: Verify switch window example test
    When User clicks on Open Window button
    Then New window is opened
    And Verify email id and close the new window

  @AutomationPracticeDone
  Scenario: Verify switch tab example test
    When User clicks on open tab button
    Then New tab is opened
    And Verify email id and close the new tab

  @AutomationPracticeDone
  Scenario Outline: Verify alert example test
    When User enters "<UserName>" in form
    And Clicks on Alert button
    Then Verify alert popup message is shown
    And Closes the alert popup
    And User enters "<UserName>" in form
    And Clicks on Confirm button
    Then Verify confirm popup message is shown
    And Closes the confirm popup

    Examples:
      | UserName         |
      | Vishal Gharat    |
      | Tvisha Gharat    |
      | Tejashree Gharat |