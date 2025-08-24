import java.util.Random;
import java.util.Scanner;

public class Bai_7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Random ram = new Random();
        int n = ram.nextInt(100) + 1;


        while(true){
            System.out.println("Nhap so du doan: ");
            int duDoan = sc.nextInt();
            if(duDoan == n && duDoan <= 100 && duDoan >= 1){
                System.out.println("Du doan dung");

                break;
            }
            else if(duDoan > n && duDoan <= 100 && duDoan >= 1){
                System.out.println("So lon hon: ");
            }
            else if(duDoan < n && duDoan >= 1 && duDoan <= 100){
                System.out.println("So nho hon: ");
            }
            else {
                System.out.println("Loi");
            }
        }




    }
}