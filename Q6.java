import java.util.Scanner;

public class Q6 {
    static void main(String[] args) {
        int n = 0;
        int a = 0, b = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms: ");
        n = sc.nextInt();
        System.out.println("Fibonacci Series: ");
        for(int  i = 0; i < n; i++){
            System.out.println(a + " ");
           int c = a+b;
            a = b;
            b = c;
        }
    }
}
