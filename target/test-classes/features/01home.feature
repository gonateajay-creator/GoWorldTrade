Feature: Go World Trade Home Page
Scenario: verify homepage title
Given user is on homepage
When print title of home page
And get another title of home page
Then driver close