 EventForge - Test Cases

 Test Case 1: Budget Conditions Passed

Input:
- Budget: 50000
- Venue: 15000
- Refreshments: 10000
- Materials: 5000
- Miscellaneous: 3000
- Reserve: 5000

 Total: 33000  
 Remaining: 17000  
 Result: GO

 Test Case 2: Expenses Exceed Budget

Input:
- Budget: 20000
- Venue: 10000
- Refreshments: 8000
- Materials: 5000
- Miscellaneous: 2000
- Reserve: 1000

 Total: 25000  
 Deficit: 5000  
 Result: NO-GO

Test Case 3: Minimum Reserve Not Available

Input:
- Budget: 30000
- Venue: 15000
- Refreshments: 8000
- Materials: 3000
- Miscellaneous: 1000
- Reserve: 5000

 Total: 27000  
 Remaining: 3000  
 Result: MODIFY

Test Case 4: Remaining Budget Exactly Equals Reserve

Input:
- Budget: 30000
- Venue: 15000
- Refreshments: 5000
- Materials: 3000
- Miscellaneous: 2000
- Reserve: 5000

 Total: 25000  
 Remaining: 5000  
 Result:** GO

 Test Case 5: Zero Remaining Budget

Input:
- Budget: 20000
- Venue: 10000
- Refreshments: 5000
- Materials: 3000
- Miscellaneous: 2000
- Reserve: 0

 Total: 20000  
 Remaining: 0  
 Result: GO
