
//Enhanced switch statement- Replace to else if statement(JAVA 14 feauture)


import java.util.Scanner;
public class DayOfTheWeek
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    
	    System.out.println("Enter the day of the week");
	    String day = sc.nextLine();
	    
	    System.out.println("Enter the weather condition of the day");
	    String weather_condition = sc.nextLine();
	    
	    switch(day){
	        case "Monday", "Tuesday", "Wednesday", "Thurday", "Friday" -> 
	               System.out.print("It is a weekday");
	        case "Saturday", "Sunday"->
	              System.out.print("It is a weekend");
	        default ->
	              System.out.println(day+ " day does not exist ");
	    }
	    
	    switch(weather_condition){
	        case "cool", "warm" -> 
	               System.out.print(" and it is a great day to exercise outside");
	        case "Rainy", "Thunderstorm"->
	               System.out.print(" and it is a bad day to excercise outside");
	       default-> System.out.println(weather_condition+ " is not valid weather condition");
	       
	    }
	    sc.close();
		
	}
}