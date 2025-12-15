Feature: Custom Object DataTable

  @customobj
  Scenario: Creating users from DataTable
    Given the following users exist
      | userName | password | rollNo | isCheck |
      | abc      | efe      | 1      | true    |
      | sfsdf    | drbdb    | 2      | false   |
