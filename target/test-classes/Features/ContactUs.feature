Feature: Contact Us Form Functionality

  Scenario: Submit Contact Us form with invalid email
    Given User is on the Contact Us Page
    When User enters in the Email ID field
    And clicks on the submit button
    Then User should see an error message indicating an invalid mail

  Scenario: Submit Contact Us form with valid details
    Given User is on the Contact Page
    When User fills all the fields with valid details
    And clicks on the submit button by user
    And User should see a success confirmation message
