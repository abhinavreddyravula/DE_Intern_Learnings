Feature: Environment Variable Demo

Background:
    * url baseUrl

Scenario: Get User using Environment URL

    Given path 'users', 1
    When method GET
    Then status 200

    * print 'Base URL =', baseUrl
    * print 'Current Environment =', envName
    * print response