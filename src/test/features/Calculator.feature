Feature: Calculator Functionality

  @datatable
  Scenario: calculator

    Then I make sure my calculator function is working correctly:

      | a  | b  | result |
      | 1  | 3  | 4      |
      | 2  | 5  | 7      |
      | 5  | 7  | 12     |
      | 10 | 15 | 25     |