Feature: Assertions Demo

Background:
    * url baseUrl

Scenario: Validate User API Using Common Assertions

    Given path 'users', 1
    When method GET
    Then status 200

    # Exact Value Assertion
    And match response.id == 1

    # Datatype Assertion
    And match response.name == '#string'

    # Field Presence Assertion
    And match response.email == '#present'

    # Partial Response Validation
    And match response contains
    """
    {
      username: 'Bret'
    }
    """

    # Business Logic Assertion
    * assert response.id > 0