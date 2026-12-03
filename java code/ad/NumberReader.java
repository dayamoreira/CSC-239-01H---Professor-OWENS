import java.util.Scanner;
import java.util.InputMismatchException;

public class NumberReader 
{

    private double lowerLimit;
    private double upperLimit;
    private int retriesAllowed;

public NumberReader(double lower, double upper, int retries) 
    {
        this.lowerLimit = lower;
        this.upperLimit = upper;
        this.retriesAllowed = retries;
    }

public NumberReader() 
    {
        this(-10.0, 10.0, 3);
    }


private class TooLowException extends Exception 
    {
    }

private class TooHighException extends Exception 
    {
    }

private class GiveUpException extends Exception 
    {
    }

private double getNumber(Scanner s)
    throws TooLowException, TooHighException   
    {

        double number = s.nextDouble();

        if (number < lowerLimit) 
        {
            throw new TooLowException();
        }

        if (number > upperLimit) 
        {
            throw new TooHighException();
        }

        return number;
    }

public double askNumber() throws GiveUpException 
    {

        Scanner s = new Scanner(System.in);

        int retries = 0;

    
        while (true) 
        {

            System.out.println("Please enter a number between "
             + lowerLimit + " and " + upperLimit + ":");

            try 
            {
                double number = getNumber(s);
                s.close();
                return number;
            } 
            catch (TooLowException e) 
            {
                System.out.println("Sorry this number is too low!");
            } 
            catch (TooHighException e)
            {
                System.out.println("Sorry this number is too high!");
            }

            catch (InputMismatchException e) {
                System.out.println("Invalid! Please enter a number.");
                s.nextLine();
            }

            retries++;

            if (retries > retriesAllowed)
            {
                s.close();
                throw new GiveUpException();
            }

        }
    }
    public static void main(String[] args)
    {

        NumberReader reader = new NumberReader();

        try
        {
            double number = reader.askNumber();
            System.out.println("Congratulations!!! Your number is: " + number);

        }
        catch (GiveUpException e)
        {
            System.out.println("Sorry you did too many attempts. That's better to giving up!");
        }
    }

}
