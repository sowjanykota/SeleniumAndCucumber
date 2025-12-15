Feature: Test DataTable Diff Scenarios

  Background: This is Background Step

  @datatable
  Scenario: This is Map Example asMaps() is used when the table has headers.
    Given When user enters username and password
      | username | password |
      | test1    | pass1    |
      | test2    | pass2    |
    Given When user enters username and password using DirectlyMap
      | username1  | password1 |
      | test111111 | pass11111 |
      | test22222  | pass2222  |