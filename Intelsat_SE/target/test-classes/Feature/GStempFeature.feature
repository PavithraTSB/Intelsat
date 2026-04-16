Feature: Airline configuration

@run
Scenario Outline: Retrieve datas from GS template
Given Retreive datas from GS template Airline specific "<Airline>" and "<Revision>" from Testdata"


Examples:
|Airline|Revision|
|DAL|RevK|