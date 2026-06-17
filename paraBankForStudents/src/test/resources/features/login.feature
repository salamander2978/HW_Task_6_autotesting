Feature: Log in to ParaBank
  As a registered ParaBank customer
  I want to log in with my username and password
  So that I can reach my Accounts Overview

  @smoke
  Scenario: Existing customer logs in successfully
    Given the ParaBank home page is open
    When the customer logs in as "john" with password "demo"
    Then the Accounts Overview page is displayed
    And the left panel greets the customer with a welcome message
