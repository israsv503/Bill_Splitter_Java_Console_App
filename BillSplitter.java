import java.util.Scanner;

public class BillSplitter {
  public static void main(String[] args) {
    // Create the Scanner object
    Scanner scanner = new Scanner(System.in);

    // Ask for the restaurant's name and save it into a variable
    System.out.println("Enter the restaurant's name: ");
    String restaurantName = scanner.nextLine();

    //Ask for the total bill amount and save it into a variable
    System.out.println("Enter the total bill amount: ");
    double billAmount = scanner.nextDouble();

    //Ask for the tip percentage that they want to leave
    System.out.println("Enter the tip percentage (e.g., 10, 15 or 20): ");
    int tipPercentage = scanner.nextInt();

    //Ask for the # of people sharing the bill with
    System.out.println("Number of people dividing the bill by: ");
    int numberOfPeople = scanner.nextInt();

    // Calculate & Print the final amount each person needs to pay
    double costPerPerson = 0;
    
    // I will use nested if statements to be able to throw different error messages (one if the numberOfPeople is not greater than 0 and one if the billAmount is not greater than 0)
    if (numberOfPeople > 0) {
      if (billAmount > 0) {
        costPerPerson = (billAmount + (billAmount * (tipPercentage / 100.00))) / numberOfPeople;

        System.out.printf("Each person needs to pay: %.2f at the restaurant: %s", costPerPerson, restaurantName);
                
      } else {
        System.out.println("Error: Bill amount must be greater than 0");      
      }
      
    } else {
      System.out.println("Error: Cannot split the bill with 0 people.");      
    }    
    
    scanner.close();
  }

}