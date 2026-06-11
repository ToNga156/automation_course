@interactions
Feature: Interactions functionality

  Background:
    Given user opens Automation Testing demo site

  @dragdrop
  Scenario Outline: Handle drag and drop interactions successfully
    Given user navigates to Drag and Drop page
    When user drags "<item>" into drop area
    Then "<item>" should be dropped successfully

    Examples:
      | item     |
      | angular  |
      | mongoDB    |
      | node     |

  @resizable
  Scenario Outline: Resize element successfully
  Given user navigates to Resizable page
  When user resizes element with "<xOffset>" and "<yOffset>"
  Then element width should be "<expectedWidth>"
  And element height should be "<expectedHeight>"

  Examples:
      | xOffset | yOffset | expectedWidth | expectedHeight |
      | 100     | 50      | 300           | 200            |
      | 150     | 80      | 350           | 230            |
