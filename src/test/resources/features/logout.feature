Feature: Logout
  As a logged-in Pelajar
  I want to log out of JTK Learn
  So that my session is terminated

  Scenario: Logout berhasil dan kembali ke halaman login
    Given User is logged in as Pelajar
    And User is on the Pelajar dashboard page
    When User clicks on the account dropdown menu in the header
    And User clicks on the "Keluar" sub-menu option
    Then The Pelajar current session is ended
    And The system redirects to the Login page
