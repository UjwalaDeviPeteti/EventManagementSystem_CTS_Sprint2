Feature: Contact Us Form Functionality

  @t0005
  Scenario: Submit Contact Us form with invalid email
    Given User is on the Contact Us Pages
    When User enters in the Email ID field from excel data "<row_index>"
    And clicking on the submit button by user
    Then User should see an error message indicating an invalid mail "<row_index>"
    
    Examples: 
      | row_index |
      |         1 |
 
  @t0006
  Scenario: Submit Contact Us form with valid details
    Given Users are on the Contact Page
    When User fills all the fields with valid details from excel data "<row_index>"
    And clicks on the submit button by the user
    And User should see a success confirmation message "<row_index>"
    
    Examples: 
      | row_index |
      |         2 |
 
