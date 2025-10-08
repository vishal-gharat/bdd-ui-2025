Feature: Automation practice examples

  Background:
    Given User is on automation practice page

  @AutomationPractice
  Scenario: Verify radio buttons are enabled or disabled test
    When User selects radio option
    Then Verify radio button selection is enabled
    And Verify other radio buttons are disabled

  @AutomationPracticeDone
  Scenario: Verify suggestion class example test
    When User enters "Ind" in suggestion
    Then Verify below Options are shown
      | British Indian Ocean Territory |
      | India                          |
      | Indonesia                      |

  @AutomationPracticeDone
  Scenario: Verify dropdown and checkbox option selection example test
    When User selects "option2" in dropdown
    And User selects "option2" in checkbox
    Then Verify correct options are selected