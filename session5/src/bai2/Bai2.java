package bai2;

public class Bai2 {
    public static void main(String[] args) {

        long start1 = System.currentTimeMillis();
        String str = "Hello";
        for (int i = 1;i<=1000000;i++){
            str += " World";
        }
        long end1 = System.currentTimeMillis();

        long start2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 1;i<=1000000;i++){
            sb.append(" World");
        }
        long end2 = System.currentTimeMillis();

        long start3 = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 1; i <= 1000000; i++) {
            sbf.append(" World");
        }
        long end3 = System.currentTimeMillis();

        System.out.println("Thoi gian thuc hien voi String: "+(end1-start1)+" ms");
        System.out.println("Thoi gian thuc hien voi StringBuilder: "+(end2-start2)+" ms");
        System.out.println("Thoi gian thuc hien voi StringBuffer: "+(end3-start3)+" ms");

    }
}
