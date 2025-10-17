@tag
Feature: Error Validations 
 I want to use this template for my feature file

Background:
 Given I landed on Ecommerce Page
 
 @ErrorValidation 
 Scenario Outline: Error Validation 
  Given Logged in with username <name> and password <password>
  Then "Incorrect email or password." message displayed
 
  Examples:
	| name                     | password    |
	| prajwalbodhale2@gmail.com| Prajwal@3   |