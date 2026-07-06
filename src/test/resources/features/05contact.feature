Feature: Contact Page

Scenario: Verify Contact Page

	Given user is on contact page
	When user clicks on contact navbar
	And user enters name
	And user enters email
	And user enters subject
	And user enters message
	Then verify send button
	