import java.util.Scanner;
//print armstrong or not
//if 153 => 1cube + 5cube + 3cube = 153 it is armstrong no
public class Armstrongno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isarm(n));


    }
    static boolean isarm(int n){
        int original = n;
        int sum = 0;
        while(n>0){
            int rem = n%10;
            int cube = rem*rem*rem;
            sum = sum+cube;
            n = n/10;
        }
        if(sum==original){
            return true;
        }
        return false;


    }
}
