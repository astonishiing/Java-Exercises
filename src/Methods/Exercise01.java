package Methods;

import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the first number: ");
        double x = input.nextDouble();
        System.out.println("Input the second number: ");
        double y = input.nextDouble();
        System.out.println("Input the third number: ");
        double z = input.nextDouble();
        System.out.println("The smallest number is..: " + smallestValue(x,y,z) );

    }
    public static double smallestValue(double x, double y, double z){
        return Math.min(Math.min(x,y), z);
    }
}