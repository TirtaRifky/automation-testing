Feature: Course Registration
  As a Pelajar on JTKLearn
  I want to register for courses
  So that I can access course materials

  Scenario: Registered student continues an enrolled course
    Given I am logged in as a registered Pelajar
    When I navigate to the course list
    And I click the "Lanjutkan Kursus" button for an enrolled course
    Then I should be taken to the course learning page

  Scenario: Unregistered student submits empty registration form
    Given I am logged in as an unregistered Pelajar
    When I navigate to the course registration form
    And I submit the form without entering any code
    Then I should see a validation error message

  Scenario: Unregistered student submits invalid registration code
    Given I am logged in as an unregistered Pelajar
    When I navigate to the course registration form
    And I enter an invalid registration code
    And I submit the form
    Then I should see an error message indicating the code is invalid

  Scenario: Unregistered student registers with valid code for a course without materials
    Given I am logged in as an unregistered Pelajar
    When I navigate to the course registration form
    And I enter a valid registration code for a course without materials
    And I submit the form
    Then I should see a message indicating the course has no materials yet

  Scenario: Unregistered student registers with valid code for a course with materials
    Given I am logged in as an unregistered Pelajar
    When I navigate to the course registration form
    And I enter a valid registration code for a course with materials
    And I submit the form
    Then I should be successfully enrolled and redirected to the course page
