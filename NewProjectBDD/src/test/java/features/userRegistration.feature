Feature: New user registration

  Scenario: Validate user is able to view after clicking on new registration
    Given User navigate to Login page
    When User clicks on new Registration button
    Then User should be able to view the Registration page