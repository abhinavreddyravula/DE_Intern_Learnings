Feature: Employee Search

Background:
  Given User launches browser
  When User enters username and password

Scenario: Search Existing Employee

  And User navigates to PIM page
  And User searches employee "Linda Anderson"
  Then Employee details should be displayed

Scenario: Verify Employee Search Box

  And User navigates to PIM page
  Then Employee search field should be visible