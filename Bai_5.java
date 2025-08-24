import java.util.Scanner;

public class Bai_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap n: ");
        int n = sc.nextInt();
        int sum = 1;
        for(int i = n ; i > 0 ; i--){
            sum = sum * i;
        }
        System.out.println(sum);




    }
}
