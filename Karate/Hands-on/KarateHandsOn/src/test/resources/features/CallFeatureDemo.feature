Feature: Call Feature Demo

Background:
    * def userData = callonce read('GetUserData.feature')

Scenario: Print Returned Values

    * print 'User ID:', userData.result.id
    * print 'User Name:', userData.result.name

Scenario: Validate Returned Values

    * match userData.result.id == 1
    * match userData.result.name == 'Leanne Graham'