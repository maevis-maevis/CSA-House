import java.util.Scanner;

public class HouseRunner
{
    public static void main(String[] args)
    {

        Scanner input = new Scanner(System.in);
        
        //create 3 house objects (one with default values)
        House house1 = new House();

        House house2 = new House("3492 The only st", false, 43, 1000000);

        House house3 = new House("2, ap csa ave, city", true, 3, 10500);

        House house4 = new House("2, ap csa ave, city", true, 3, 10500);

        //compare two houses to each other and print the result
        House.equals(house3, house4);

        //print one of the houses' instance variables
        System.out.println(house1.getSquareFootage());

        //change an instance variable for one of the houses
        int newSquareFootage = 1;
        int tempFootage = house2.getSquareFootage();

        boolean validInput = false;

        while (validInput == false)
        {
            System.out.println("What is the correct square footage for house 2?");
            newSquareFootage = input.nextInt();
            if (newSquareFootage <= 0)
            {
                validInput = false;
            }
            else
            {
                house2.setSquareFootage(newSquareFootage);
                validInput = true;
            }
        }
        System.out.println("Square footage changed from " + tempFootage + " to " + house2.getSquareFootage() + ". Which is a difference of: " + (tempFootage - house2.getSquareFootage()));
        System.out.println("The updated listing for house 2 is: " + house2.toString());
        

        //print one of the houses' descriptions
        System.out.println(house3.toString());

        //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
        System.out.println("What is the start time of the showing? (in hours)");
        int startHour = input.nextInt();

        System.out.println("What is the end time of the showing? (in hours)");
        int endHour = input.nextInt();

        System.out.println("What are the showing minutes? (in minutes) ");
        int showingMinutes = input.nextInt();

        System.out.println(House.printShowingSchedule(startHour, endHour, showingMinutes));

        input.close();
    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/
