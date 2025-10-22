Feature: Deals data creation 

Scenario: Free CRM create a new deal scenario

Given User is present on Login Page 
When Title of the Login Page is FREE CRM
Then User enters the username and password
| reddybabuaa | bolleddupati |
Then User clicks on Login button 
Then User is on Homepage
Then User moves to new deals page
Then User enters deals details 
| test deal | 1000 | 50 | 10 |
| test deal | 2000 | 60 | 30 |
| test deal | 3000 | 70 | 40 |
Then Close the browser

#Scenario Outline: Free CRM create a new deal scenario
#Given User is present on Login Page 
#When Title of the Login Page is FREE CRM
#Then User enters the "<username>" and "<password>" 
#Then User clicks on Login button 
#Then User is on Homepage
#Then User moves to new deals page
#Then User enters deals details "<title>" and "<amount>" and "<probability" and "<commission>"
#Then Close the browser
#
#
#Examples:
#| username | password | title | amount | probability | commission |
#| reddybabuaa | bolleddupati | testdeal | 1000 | 50 | 10 | 
#| reddybabuaa | bolleddupati | testdeal1 | 2000 | 60 | 20 |
#| reddybabuaa | bolleddupati | testdeal2 | 3000 | 70 | 30 |

