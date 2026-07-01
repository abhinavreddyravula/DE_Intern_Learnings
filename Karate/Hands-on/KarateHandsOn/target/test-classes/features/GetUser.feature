Feature: JSONPlaceholder API Testing

Background:
    * url 'https://jsonplaceholder.typicode.com'

Scenario: GET User
    Given path 'users', 1
    When method GET
    Then status 200
    And match response.id == 1

Scenario: GET Post
    Given path 'posts', 1
    When method GET
    Then status 200
    And match response.id == 1

Scenario: CREATE Post
    Given path 'posts'
    And request
    """
    {
      "title": "Karate API",
      "body": "Learning Karate",
      "userId": 1
    }
    """
    When method POST
    Then status 201
    And match response.title == 'Karate API'

Scenario: UPDATE Post
    Given path 'posts', 1
    And request
    """
    {
      "id": 1,
      "title": "Updated Title",
      "body": "Updated Body",
      "userId": 1
    }
    """
    When method PUT
    Then status 200
    And match response.title == 'Updated Title'

Scenario: DELETE Post
    Given path 'posts', 1
    When method DELETE
    Then status 200