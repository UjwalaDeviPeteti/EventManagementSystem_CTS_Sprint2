Feature: Booking Form Functionality

  Scenario: Submit booking form with all fields blank
    Given 	User is on the Booking Page
    When 	User clicks on the Book Now button
    Then 	User should see validation messages for all required fields

 Scenario: Submit booking form with invalid email
  Given The User is on the Booking Page
  When  fills the booking form with the following detail
  And   clicks on the Book Now button
  Then  User should see an error message indicating an invalid email format

   Scenario: Submit booking form with non-numeric phone number
    Given  launching the Booking Page
    When   User fills the booking form with following details invalid phoneno
    And    click on the Book Now button
    Then   User should see an error message indicating phone number must be numeric
 
 Scenario: Submit booking form with valid details
    Given   User launches  the Booking Page
    When   User fills the booking form with following valid data 
    And   clicks on the BookNow button
    Then   User should see a confirmation message