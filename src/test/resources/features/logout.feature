Feature: Logout
  As a logged-in user of JTKLearn
  I want to log out of the application
  So that my session is securely terminated

  Scenario: Admin logout
    Given I am logged in as Admin
    When I click the logout button
    Then I should be redirected to the login page
    And accessing internal Admin URLs without login should be denied

  Scenario: Pengajar logout
    Given I am logged in as Pengajar
    When I click the logout button
    Then I should be redirected to the login page
    And accessing internal Pengajar URLs without login should be denied

  Scenario: Pelajar logout
    Given I am logged in as Pelajar
    When I click the logout button
    Then I should be redirected to the login page
    And accessing internal Pelajar URLs without login should be denied

  Scenario: Session timeout after logout
    Given I am logged in as a user
    When I log out from the application
    And I use the browser back button
    Then I should not be able to access the previous dashboard page
