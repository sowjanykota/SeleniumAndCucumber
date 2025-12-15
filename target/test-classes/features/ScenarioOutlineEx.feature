@Test2
Feature: Verify Scenario Outline

  Background: User should Navigate to Facebook Login Page
    Given I am on Facebook Login Page


  @Smoke
  Scenario Outline: I wanted to run the test multiple times with Exmples
    When I Enter the username as '<username>' and password as '<password>'
    And Verify the error message '<error>'
    Examples:
      | username | password | error  |
      | test1    | pass1    | error1 |
      | test2    | pass2    | error2 |
      | test3    | pass3    | error3 |