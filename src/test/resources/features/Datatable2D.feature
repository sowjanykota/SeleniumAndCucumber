Feature: Test DataTable Diff Scenarios

  Background: This is Background Step

  @2d
  Scenario: This is Map Example asMaps() is used when the table has headers.
    Given When user enters username and password without Header
      | test12d | pass12d |
      | test2d  | pass2d  |

  @2d
  Scenario: This is Map Example asMaps() is used when the table has headers with DataTble.
    Given When user enters username and password without Header with DataTble
      | test12datatable | pass12datatable |
      | test2d          | pass2d          |