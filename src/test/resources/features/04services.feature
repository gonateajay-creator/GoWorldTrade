Feature: Services Page

Scenario: Verify Services Page

Given user is on services page
When user clicks on services navbar
And print services heading
And print product sourcing
And print buyer support
And print logistics service
And print quality service
Then services displayed successfully