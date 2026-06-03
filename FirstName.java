package day7;

import java.util.Scanner;

public class FirstName {
      static String getFirstName(String fullName) {
        return fullName.substring(0, fullName.indexOf(" "));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Full Name: ");
        String fullName = sc.nextLine();

        System.out.println("First Name: " + getFirstName(fullName));
    }
}
