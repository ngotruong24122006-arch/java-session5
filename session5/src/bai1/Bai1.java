package bai1;

import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String email = scanner.nextLine();

        email = email.trim();

        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        if (email.matches(regex))
            System.out.println("email hop le");
        else
            System.out.println("email khong hop le");
    }
}
