Feature: Get User Data

Scenario:

    Given url baseUrl
    And path 'users', 1
    When method GET
    Then status 200

    * def result =
    """
    {
      id: #(response.id),
      name: '#(response.name)'
    }
    """