Feature: Guest user view

@Smoke
  Scenario: Validate guest user is able to view products without login in
    Given User navigate to online products page
    When User clicks on formal shoes dropdown
    Then User should be able to view the prodcut