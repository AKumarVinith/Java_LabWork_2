package q4;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {

        double c;

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter your Body Weight:");
        double bw= scanner.nextDouble();

        c= bw*19;

        System.out.println("Calories: "+String.format("%.2f",c));
    }
}
