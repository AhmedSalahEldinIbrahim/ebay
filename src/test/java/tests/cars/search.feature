Feature: car

  @Search
  Scenario Outline: check that user landed on the main page.
    Given  User can search for "<carType>"
    When User click on search button
    Then the number of result should appeared "<result>"
    When User click on Manual checkbox

    Examples:
      | carType    | result                   |
      | mazda mx-5 | 3 results for mazda mx-5 |

