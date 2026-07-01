Feature: JSON Schema Validation

Background:
    * url baseUrl

Scenario: Validate User Schema

    Given path 'users', 1
    When method GET
    Then status 200

    * def userSchema =
    """
    {
      id: '#number',
      name: '#string',
      username: '#string',
      email: '#string'
    }
    """

    And match response contains userSchema

Scenario: Validate Data Types

    Given path 'users', 1
    When method GET
    Then status 200

    And match response.id == '#number'
    And match response.name == '#string'
    And match response.email == '#string'

Scenario: Validate Fields Are Present

    Given path 'users', 1
    When method GET
    Then status 200

    And match response.id == '#present'
    And match response.name == '#present'
    And match response.email == '#present'

Scenario: Validate User Response Using Contains

    Given path 'users', 1
    When method GET
    Then status 200

    And match response contains
    """
    {
      id: '#number',
      name: '##string'
    }
    """