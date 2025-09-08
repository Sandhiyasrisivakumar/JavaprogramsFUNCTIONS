import java.util.Scanner;
//to print nth fibonacci no 0,1,1,2,3,5,8,13...
public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = fibo(n);
        System.out.println(res);

    }
    static int fibo(int n) {
        int a = 0;
        int b = 1;
        int c = 2;
        while (c<=n){
            int temp = b;
            b = b+a;
            a = temp;
            c++;
        }
        return b;


    }
}
