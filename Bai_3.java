import java.util.Scanner;
import java.util.*;
public class Bai_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap chieu rong: ");
        int chieuCao = sc.nextInt();
        System.out.println("Nhap chieu dai: ");
        int chieuDai = sc.nextInt();
        for(int i = 0; i < chieuCao; i++) {
            for(int j = 0; j < chieuDai; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


    }
}


