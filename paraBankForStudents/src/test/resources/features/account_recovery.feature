Feature: Recover ParaBank login information
  As a customer who forgot my credentials
  I want to open the account-recovery form
  So that I can look up my login information

  @regression
  Scenario: Customer can reach the account-recovery form
    Given the ParaBank home page is open
    When the customer opens the account recovery form
    Then the account recovery form is displayed
