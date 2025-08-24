import java.util.Random;
import java.util.Scanner;

public class Bai_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int tong = 0;
        int dem = 0;
        while (true) {
            System.out.print("Nhap so: ");
            n = sc.nextInt();
            tong +=n;

            if(n == 0){
                break;
            }
            else{
                dem++;
            }
        }
        double d = tong / dem;
        System.out.println(d);
    }
}
