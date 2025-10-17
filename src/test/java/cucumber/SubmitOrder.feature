@tag
Feature: Purchase the order from Ecommerce Website 
 I want to use this template for my feature file



 Background:
 Given I landed on Ecommerce Page

 
 @Regression 
 Scenario Outline: Positive test of submitting order
  Given Logged in with username <name> and password <password>
  When I add product <productName> to Cart
  And checkout <productName> and submit the order
  Then "Thankyou for the order." message is displayed on Confirmation Page 
  Examples:
	| name                      | password    | productName |
	| prajwalbodhale2@gmail.com | Prajwal@123 | ZARA COAT 3 |