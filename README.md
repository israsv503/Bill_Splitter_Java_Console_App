# Bill Splitter

This is a simple Java console application designed to calculate shared dining costs. It handles tip calculations, precise currency formatting, and it also validates user inputs to prevent errors.

## Features
* **User Input Handling:** Interactive prompts using `java.util.Scanner`.
* **Currency Formatting:** Uses `printf` to ensure 2-decimal precision for monetary values.
* **Logic & Math:** accurately calculates tips and divides totals among multiple people.
* **Error Handling:** Includes nested logic to prevent invalid inputs (e.g., negative bills or 0 people).

## Technologies Used
* **Language:** Java
* **Editor:** VS Code

## Challenges & Learnings
* **Precision Formatting:** Initially, the output displayed too many decimal places (e.g., `38.33333`). I learned to use `System.out.printf` with `%.2f` to strictly format the output for currency, while also mixing string variables (`%s`) into the same print statement.
* **Control Flow Logic:** A major challenge was ensuring the program stopped calculating if an error occurred. I had to restructure the code to ensure the success message didn't print if the input validation failed.
* **User Experience (UX) Decisions:** I evaluated the trade-off between using Logical Operators (`&&`) for cleaner code versus Nested `If` statements. I chose the nested approach to provide specific, distinct error messages for different invalid inputs (one if the numberOfPeople is not greater than 0 and one if the billAmount is not greater than 0).

## How to Run
1.  Clone the repository.
2.  Open the terminal in the project folder.
3.  Compile the code:
    ```bash
    javac BillSplitter.java
    ```
4.  Run the application:
    ```bash
    java BillSplitter
    ```

## Example Usage
```text
Enter the restaurant's name: 
LAVO Los Angeles
Enter the total bill amount: 
100
Enter the tip percentage: 
15
Number of people dividing the bill by: 
3
Each person needs to pay: 38.33 at the restaurant: LAVO Los Angeles
