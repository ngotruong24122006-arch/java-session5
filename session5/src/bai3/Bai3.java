package bai3;

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String mKhau = scanner.nextLine();

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%])[A-Za-z\\d@#$!%]{8,}$";

        if (mKhau.matches(regex))
            System.out.println("Mat khau hop le");
        else System.out.println("Mat khau khong hop le");
    }
}
