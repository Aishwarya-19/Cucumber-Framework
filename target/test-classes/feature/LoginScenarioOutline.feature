Feature: Salesforce Login application
Scenario Outline: Salesforce login page
Given initialize the browser with chrome
And Navigate to URL "https://login.salesforce.com/?locale=in"
When user enters <username> and <password> and clicks on login button
Then user should be logged in successfuly

Examples:
|username||password|
|test1||test1psd1|
|test2||test2psd2|
