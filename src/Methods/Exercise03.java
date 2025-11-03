package Methods;

import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("input String");
        String str = input.nextLine();

        System.out.println("The middle character is... " + middleCharacter(str));
    }

    public static String middleCharacter(String str){
        int position;
        int length;
        if(str.length() % 2 == 0){
            position = str.length() / 2 - 1;
            length = 2;
        }else{
            position = str.length() / 2;
            length = 1;
        }
        return str.substring(position, position + length);
    }
}
