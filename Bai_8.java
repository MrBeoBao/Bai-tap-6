import java.util.Random;
import java.util.Scanner;

public class Bai_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);




        while (true) {
            System.out.print("Nhap n 1-10: ");
            int n = sc.nextInt();

            if(n >= 1 && n <= 10){
                System.out.println("Nhap dung roi");
                break;
            }
            else{
                System.out.print("Loi nhap lai: ");
            }
        }




    }
}

