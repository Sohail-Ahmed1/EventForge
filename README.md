EVENTFORGE - Event Budget Analyzer

1. Project Overview

EventForge is a simple Java console-based application that helps users check whether an event can be organized within an available budget.

The program takes the available budget and different event expenses as input. It calculates the total expenditure and remaining budget, then provides a recommendation.

 2. Problem Statement

Planning an event requires proper budget management. Sometimes expenses exceed the available budget or leave insufficient money for unexpected costs.

EventForge helps users analyze their event budget before making a final decision.

3. Objectives

- Calculate total event expenses.
- Calculate the remaining budget.
- Identify budget deficits.
- Check whether the minimum reserve is available.
- Provide a GO, MODIFY, or NO-GO recommendation.

 4. Technologies Used

- Programming Language: Java
- Input: Scanner
- Output: Console
- IDE: Visual Studio Code 

 5. Features

- Takes budget and expense details from the user.
- Calculates total expenses automatically.
- Displays remaining budget or budget deficit.
- Checks budget and minimum reserve conditions.
- Allows users to evaluate multiple events.

 6. Java Concepts Used

- Variables and data types
- Scanner class
- Arithmetic operators
- Relational operators
- Boolean variables
- If-else statements
- Do-while loop
- String comparison

 7. How to Run

1. Install Java Development Kit (JDK).
2. Save the source code as project6.java.
3. Open the terminal in the project folder.
4. Compile the program:

   javac project6.java

5. Run the program:

   java project6

 8. Sample Input

Available budget: 50000
Venue cost: 15000
Refreshments cost: 10000
Materials cost: 5000
Miscellaneous cost: 3000
Minimum reserve: 5000

 9. Expected Recommendation

GO - Budget and reserve conditions passed.

 10. Limitations

- The application works only through the console.
- It does not save event information permanently.
- It handles one event evaluation at a time before asking whether to continue.
- Input validation can be improved.

 11. Future Improvements

- Add stronger input validation.
- Save event details in a file or database.
- Generate detailed event budget reports.
- Develop a graphical user interface.

 12. Author

Developed as a Java fundamentals mini-project.
