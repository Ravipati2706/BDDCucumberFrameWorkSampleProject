Feature: Free CRM create new contact 

Scenario Outline: Free CRM create a new contact Test

Given User is present on Login Page 
When Title of the Login Page is FREE CRM
Then User enters the "<username>" and "<password>" 
Then User clicks on Login button 
Then User is on Homepage
Then User moves to contacts link
Then User enters contact details "<firstname>" and "<lastname>" and "<position>"
Then Close the browser

Examples:

| username    | password     | firstname | lastname | position |
| reddybabuaa | bolleddupati | John      | bruck    | QA       |
| reddybabuaa | bolleddupati | peter     | stub     | DEV      |