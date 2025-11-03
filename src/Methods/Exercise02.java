package Methods;

import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the first number: ");
        double x = input.nextDouble();
        System.out.println("Input the second number: ");
        double y = input.nextDouble();
        System.out.println("Input the third number: ");
        double z = input.nextDouble();
        System.out.println("The average number is..: " + average(x,y,z) );
    }

    public static double average(double x, double y, double z){
        return (x+y+z) / 3;
    }

}
