import java.util.Scanner;
import java.util.*;
public class Bai_2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap n 2-9: ");
        int n = sc.nextInt();
        for(int i = 1; i <= 10; i++) {
            System.out.println(i + " * " + n +" = " + (n*i));

        }
    }
}


