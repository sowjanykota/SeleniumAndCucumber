@Test1
Feature: This is LoginPage Functionality
  Background: User Navigate to Facebook Page
    Given I am on Facebook Login Page




  @Smoke @Regression #Scenario with AND
  Scenario: Login With Valid credentails
    When I enter username as 'abc
    And I enter password as1 'test'
    Then Login should fail

  @Regression  #Scenario with BUT
  Scenario: Login second
    When I enter username as 'abc'
    And I enter password as1 'test2'
    Then Login should fail
    But Relogin option should be available