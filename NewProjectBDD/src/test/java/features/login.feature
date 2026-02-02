Feature: Logged in user view

@Smoke
  Scenario Outline: Validate user is able to view after login in
    Given User navigate to Login page
    When User enter "<username>" and "<password>"
    Then User should be able to view the prodcut category

  Examples: 
  | username  | password |
  | Scott.gale@gmail.com | P@sword |
  
  
  
