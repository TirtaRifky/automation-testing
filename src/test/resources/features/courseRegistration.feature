Feature: Course Registration
  As a Pelajar
  I want to enroll in courses on JTK Learn
  So that I can access course materials

  Scenario: Enrolling gagal — kode pendaftaran kosong
    Given User is logged in as Pelajar
    And User is not yet enrolled in the target course
    And User has navigated to the course overview page and clicked the "Daftar" button
    When User leaves the enrollment code input field empty
    And User clicks the submit button
    Then Enrollment is not processed
    And A validation error message is displayed informing that the enrollment code field cannot be empty

  Scenario: Enrolling gagal — kode pendaftaran invalid
    Given User is logged in as Pelajar
    And User is not yet enrolled in the target course
    And User has navigated to the course overview page and clicked the "Daftar" button
    When User enters an invalid enrollment code in the input field
    And User clicks the submit button
    Then Enrollment is not processed
    And An error message is displayed informing that the enrollment code is invalid

  Scenario: Enrolling berhasil — kode pendaftaran valid
    Given User is logged in as Pelajar
    And User is not yet enrolled in the target course
    And User has navigated to the course overview page and clicked the "Daftar" button
    When User enters a valid enrollment code in the input field
    And User clicks the submit button
    Then Enrollment is processed
    And A valid success message of a successful enrollment is displayed
