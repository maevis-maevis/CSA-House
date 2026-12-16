import java.util.Scanner;

public class House
{
    Scanner input = new Scanner(System.in);
    //create 4 instance variables (one String, one boolean, two integers)

    private String address;
    private boolean forSale;
    private int bedrooms;
    private int squareFootage;

    //create a default constructor

    public House()
    {
        address = "1234 Street, city, state, country, zip";
        forSale = true;
        bedrooms = 1;
        squareFootage = 20;
    }


    //create a constructor

    public House (String addressTemp, boolean forSaleTemp, int bedroomsTemp, int squareFootageTemp)
    {
        address = addressTemp;
        forSale = forSaleTemp;
        bedrooms = bedroomsTemp;
        squareFootage = squareFootageTemp; 
    }

    //create 4 accessors/"Getters"
    public String getAddress()
    {
        return address;
    }

    public boolean getForSale()
    {
        return forSale;
    }

    public int getBedrooms()
    {
        return bedrooms;
    }

    public int getSquareFootage()
    {
        return squareFootage;
    }


    //create 4 mutators/"Setters"

    public void setAddress(String newAddress)
    {
  
            address = newAddress; 
        
    }

    public void setForSale(boolean newForSale)
    {
  
            forSale = newForSale; 
    
    }

    public void setBedrooms(int newBedrooms)
    {
        if(newBedrooms >= 0)
        {
            bedrooms = newBedrooms;
        }
    }

    public void setSquareFootage(int newSquareFootage)
    {
        if(newSquareFootage >= 0)
        {
            squareFootage = newSquareFootage; 
        }
     
        
    }

    //create a toString method

    public String toString()
    {
        return "The address is, " + address + ", its for-sale status is " + forSale + ", it has " + bedrooms + " bedrooms." + "It has " + squareFootage + " square feet."; 
    }

    //create a .equals method

    public static void equals(House one, House two)
    {
        if(one.toString().equals(two.toString())||one.toString() == two.toString())
        {
            System.out.println("These are the same listings");
        }
        else
        {
            System.out.println("These are different listings");
        }
    }

    //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */

    public static int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    {

        //converting to minutes
        startHour *= 60;
        endHour *= 60; 

        int showingTimes = 0;

        int showingHour = endHour-startHour; 
        while(showingHour >= showingMinutes)
        {
            showingHour -= showingMinutes;
            showingTimes ++;
        }

        return showingTimes;
    }
}
