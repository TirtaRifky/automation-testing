Feature: Login
  As a registered user of JTKLearn
  I want to log into the application
  So that I can access my dashboard based on my role

  Scenario: Admin login with valid credentials
    Given I am on the JTKLearn login page
    When I enter valid Admin username and password
    And I click the login button
    Then I should be redirected to the Admin dashboard

  Scenario: Admin login with invalid credentials
    Given I am on the JTKLearn login page
    When I enter invalid Admin username or password
    And I click the login button
    Then I should see an error message indicating login failure

  Scenario: Pengajar login with valid credentials
    Given I am on the JTKLearn login page
    When I enter valid Pengajar username and password
    And I click the login button
    Then I should be redirected to the Pengajar dashboard

  Scenario: Pengajar login with invalid credentials
    Given I am on the JTKLearn login page
    When I enter invalid Pengajar username or password
    And I click the login button
    Then I should see an error message indicating login failure

  Scenario: Pelajar login with valid credentials
    Given I am on the JTKLearn login page
    When I enter valid Pelajar username and password
    And I click the login button
    Then I should be redirected to the Pelajar dashboard
    And the navigation bar should display correctly

  Scenario: Pelajar login with invalid credentials
    Given I am on the JTKLearn login page
    When I enter invalid Pelajar username or password
    And I click the login button
    Then I should see an error message indicating login failure
