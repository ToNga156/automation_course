@sharevalue
Feature: Share Values Between Scenarios

  Background:
    Given I set "orderNumber" value to "12345" in this scenario

  Scenario: Get Shared Values
    Then I verify the retrieved "orderNumber" value is "12345"