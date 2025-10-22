Feature: Free CRM Login Feature Test

 #Without example keyword

#Scenario: Free CRM Login Test Scenario 
#When Title of the Login Page is FREE CRM
#Then Users enters the "reddybabuaa" and "bolleddupati" 
#Then User clicks on Login button 
#Then User is on Homepage

 #With Examples keyword
Scenario Outline: Free CRM Login Test Scenario
Given User is present on Login Page
When Title of the Login Page is FREE CRM
Then User enters the "<username>" and "<password>" 
Then User clicks on Login button 
Then User is on Homepage
Then Close the browser

Examples:
| username | password |
| reddybabuaa | bolleddupati|
