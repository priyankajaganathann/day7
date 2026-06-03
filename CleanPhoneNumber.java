package day7;

    import java.util.Scanner;

public class CleanPhoneNumber {
    static String removeSpaces(String phone) {
        return phone.replace(" ", "");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.println("Clean Number: " + removeSpaces(phone));
    }
}

