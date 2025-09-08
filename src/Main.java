import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //q:take input 2no and sum it.
       int ans = sum2();//call the function
         System.out.println(ans);

        int ans2 = sum3(10,20);
        System.out.println(ans2);

    }
    //pass thye value of numbers when you are calling function in main()
    static int sum3(int a,int b){//arguments
        int sum = a+b;
        return sum;
    }

    //return the value
    static  int sum2(){ //here return type is integer so int is given
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num1");
        int num1 = sc.nextInt();
        System.out.println("enter num2");
        int num2 = sc.nextInt();
        int sum = num1+num2;
        return sum;

    }
     static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num1");
        int num1 = sc.nextInt();
        System.out.println("enter num2");
        int num2 = sc.nextInt();
        int sum = num1+num2;
        System.out.println(sum);

    }
    /* return_type name(arguments){
    //body
    return statement;

     */
}
