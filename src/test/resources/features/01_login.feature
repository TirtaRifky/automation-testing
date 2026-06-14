Feature: Login
  As a Pelajar
  I want to log into JTK Learn
  So that I can access my dashboard

  Scenario: Login berhasil dengan kredensial valid
    Given User has navigated to the JTK Learn login page
    When User enters valid username and password
    And User clicks the login button
    Then User is navigated to the Pelajar dashboard page
    And User can see the navigation bar for Pelajar role

  Scenario: Login gagal karena username kosong
    Given User has navigated to the JTK Learn login page
    When User leaves the username field empty
    And User enters a password
    And User clicks the login button
    Then Login is unsuccessful
    And A validation error message is displayed informing that the username field cannot be empty
