Feature: Free CRM app test 

Scenario Outline: free crm create deal test 
  Given user enters "<username>" and "<password>"
	Then user is on deal page 
	Then user fills the deals form "<Title>" and "<Amount>" and "<Probability" and "<Commission>"
	Then deal is created
	
	Examples:
	| username | password | Title | Amount | Probability | Commission |
| reddybabuaa | bolleddupati| test1 | 100 | 10 |	20 |