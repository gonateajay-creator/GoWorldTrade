Feature: Go Worls Trade About Page
Scenario: verify about page title
Given user is on about page
When click on about in navbar
And print title of about page
And print 1st card info
And print 2nd card info
And print 3rd card info
Then info display succesfully