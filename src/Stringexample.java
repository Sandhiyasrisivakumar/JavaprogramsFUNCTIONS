import java.util.Scanner;

public class Stringexample {
    public static void main(String[] args) {
       // String res = greet();//calling the function
       // System.out.println(res);
        Scanner sc = new Scanner(System.in);
        System.out.println("enter name");
        String name = sc.next();

        String mess = mygreet(name); //value of parameterssandy
        System.out.println(mess);
    }
    static String mygreet(String name){//giving parameters
        String message = "hai" + name;
        return message;
    }
    static String greet(){ //return type-string
        String greeting = "hello";
        return greeting;
    }
}

