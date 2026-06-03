package day7;

import java.util.Scanner;

public class FileNameOnly {
    static String getFileName(String file) {
        return file.substring(0, file.lastIndexOf("."));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter File Name: ");
        String file = sc.nextLine();

        System.out.println("File Name: " + getFileName(file));
    }
}

