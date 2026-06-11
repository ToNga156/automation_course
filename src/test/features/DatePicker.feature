Feature: Date Picker functionality

  Background:
    Given user opens Automation Testing demo site

  @datepicker
  Scenario Outline: Select date successfully
    Given user navigates to Date Picker page
    When user selects "<date>" from date picker
    Then selected date should be "<date>"

    Examples:
      | date       |
      | 06/01/2026 |
      | 12/25/2016 |
      | 01/15/2027 |
