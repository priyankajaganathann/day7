package day7;

import java.util.Scanner;

public class cleanName {
     static String cleanName(String name) {
        return name.trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Cleaned Name: " + cleanName(name));
    }
}
