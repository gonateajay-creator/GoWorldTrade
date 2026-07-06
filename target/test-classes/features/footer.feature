Feature: Footer Testing

Scenario: Verify Footer

	Given user is on footer page
	When open contact page
	And verify footer text
	And verify quick links
	And verify services footer
	Then verify contact footer
	And click facebook logo
    And click instagram logo
      And click Telegram logo
    And click linkedin logo
    And click twitter logo
   And click Youtube logo
  