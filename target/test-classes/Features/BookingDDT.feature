Feature: Booking Form Functionality
  
  @t0001
  Scenario Outline: Submit booking form with all fields blank
    Given 	Users are on the Booking Page
    When 	User clicks on the Book Now button with excel row "<row_index>"
    Then 	User should see validation messages for all required fields  "<row_index>"
       Examples: 
      | row_index |
      |         1 |

@t0002
 Scenario Outline: Submit booking form with invalid email
  Given The Users are on the Booking Page
  When  fills the booking form with the following detail excel row "<row_index>"
  And   clicks on the Book Now buttons by the user 
  Then  User should see an error message indicating an invalid email format "<row_index>"
  
     Examples: 
      | row_index |
      |         2 |

   @t0003
   Scenario Outline: Submit booking form with non-numeric phone number
    Given  launching the Booking Pages by user
    When   User fills the booking form with following details invalid phoneno excel row "<row_index>"   
    And    click on the Book Now buttons by user
    Then   User should see an error message indicating phone number must be numeric "<row_index>"
 
    Examples: 
      | row_index |
      |         3 |
 
 @t0004
 Scenario Outline: Submit booking form with valid details
    Given   User launching  the Booking Page
    When   User fills the booking form with following valid data  excel row "<row_index>"  
    And   clicks on the BookNow button by the user
    Then   User should see a confirmation message "<row_index>"
 
    Examples: 
      | row_index |
      |         4 |