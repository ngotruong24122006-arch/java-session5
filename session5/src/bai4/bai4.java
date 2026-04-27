package bai4;

import java.util.Random;
import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();

        StringBuilder sb = new StringBuilder(n);
        for (int i = 0;i<n;i++){
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        System.out.println(sb.toString());
    }
}
