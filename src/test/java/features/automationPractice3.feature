Feature: Automation practice examples 3

  Background:
    Given User is on automation practice page

  @AutomationPracticeDone
  Scenario: Verify courses and instructor names are displayed based on price
    When User scrolls to Web Table Example
    Then Verify courses are displayed based on price
      | 25 |
    And Verify course instructor is displayed based on price
      | 25 |

    @AutomationPracticeDone
    Scenario: Verify hide and show element example test
      When User clicks on hide
      Then Verify hideShow element is not visible
      And When user click on show
      Then Verify hideShow element is visible

  @AutomationPracticeDone
  Scenario: Verify mouse hover element example test
    When User clicks on top
    Then Verify user is on top of the page
    And When user click on reload
    Then Verify page is reloaded