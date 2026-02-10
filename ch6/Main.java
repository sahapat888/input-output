import com.npru.se.SubMain ;
import java.util.Scanner ;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        IO.println("Input yourname :");
        String name = input.nextLine();
        IO.println("Input yourage :" );
        byte age = input.nextByte();

        IO.println("Your Name is  "+name +"and Your age is   "+age );
        
        if (age >= 18 ) {
            IO.println(name.toUpperCase()+" You can Vote");
        }else {
        IO.println(name.toUpperCase()+" You can not Vote");
        }
        

        //int amountOfStundent = 20 ;
        //double price = 23.50 ;
        //String productName = "Mocha Coffee" ;

       // System.out.printf ("Number of Student : %d %n " , amountOfStundent);
        //System.out.printf ("Price is : %.2f \n " , price);
        //System.out.printf ("%s  : %.2f \n " , productName ,price);
      //  System.out.println("Hello Main");

       // SubMain sub = new SubMain();
       // sub.HelloSubMain();
    }
}
