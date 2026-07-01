Feature: OrangeHRM Login

Background:
  Given User launches browser

Scenario: Valid Login

  When User enters username and password
  Then User should be logged in successfully

Scenario: Verify Page Title

  Then Verify login page title