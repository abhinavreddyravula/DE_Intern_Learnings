Feature: API Chaining Demo

Background:
    * url 'https://jsonplaceholder.typicode.com'

Scenario: Get Post and Reuse ID

    Given path 'posts', 1
    When method GET
    Then status 200

    * def postId = response.id
    * def title = response.title

    Given path 'posts', postId
    When method GET
    Then status 200

    And match response.title == title