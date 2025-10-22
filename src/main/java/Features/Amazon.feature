Feature: Home Page
In order to check my order details 
As a registered user

Background:
Given 	a registered user existes
Given  user is on Amazon login page
When  user enters username
And user enters password 
And user clicks on login button
Then user navigates to orders page 

Scenario: check previous order details
When user clicks on orders link
Then user checks the previous order details

Scenario: check open order details
When user clicks on open order link
Then user checks the open order details

Scenario: check cancelled order details
When user clicks on cancelled order link
Then user checks the cancelled order details




