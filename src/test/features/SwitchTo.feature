Feature: Switch To functionality

  Background:
    Given user opens Automation Testing demo site

  @alert
  Scenario Outline: Handle different alert types successfully
    Given user navigates to Alerts page
    When user opens "<alertType>" alert section
    And user performs "<action>" on alert
    Then "<expectedResult>" should be displayed

    Examples:
      | alertType         | action            | expectedResult                |
      | textbox           | enter random text | prompt result message         |
      | ok and cancel     | dismiss           | cancel message                |
      | simple alert      | accept            | alert closed successfully     |

  @window
  Scenario Outline: Handle different window types successfully
    Given user navigates to Windows page
    When user opens "<windowType>" window section
    And user clicks "<buttonType>" button
    And user switches to Selenium window
    Then Selenium page should display successfully

    Examples:
      | windowType      | buttonType              |
      | new tab         | open new tab            |
      | separate window | open separate window    |
      | multiple window | open multiple windows   |

  @frame
  Scenario Outline: Handle different frame types successfully
    Given user navigates to Frames page
    When user switches to "<frameType>"
    And user inputs random text into iframe textbox
    Then "<result>" should be displayed

    Examples:
      | frameType                    | result                                |
      | single iframe                | iframe textbox should display text    |
      | parent and child iframe      | nested iframe textbox should display text |