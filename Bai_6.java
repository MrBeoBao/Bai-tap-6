import java.util.Scanner;

public class Bai_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap n: ");
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 0; i <= n; i++){
            while(n != 0){
                int dem = n % 10;
                n /= 10;
                sum += dem;
            }
        }
        System.out.println(sum);




    }
}
