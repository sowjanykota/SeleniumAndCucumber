Feature: Test DataTable Diff Scenarios

  Background: This is Background Step

  @listofmaps
  Scenario: This is Map Example asMaps() is used when the table has headers.
    Given When user enters username and password with header
      | username | password |
      | test12d  | pass12d  |
      | test2d   | pass2d   |

  @listofmaps
  Scenario: This is Map Example asMaps() is used when the table has headers and datatble.
    Given When user enters username and password with header and datatble
      | username | password |
      | test12d  | pass12d  |
      | test2d   | pass2d   |

