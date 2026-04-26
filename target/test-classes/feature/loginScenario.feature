Feature: Salesforce login application
Scenario: Valid login test
Given initialize the driver
When navigate to url
And user enter id and password
Then user should be able to login successfully