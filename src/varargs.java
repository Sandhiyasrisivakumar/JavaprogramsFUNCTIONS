import java.util.Arrays;

public class varargs {
    public static void main(String[] args) {
       // fun(2,4,4,5,5,5,6,6);
       multiple(2,3,"sandy","keerthi","aarthi");
        demo(10,20,30,40);
        demo("sandy","animal","mango");
    }
    static void demo(int ...v){
        System.out.println(Arrays.toString(v));

    }
    static void demo(String ...v){
        System.out.println(Arrays.toString(v));

    }

    static void multiple(int a,int b,String ...v){//variable length arguments must be always at last.
        System.out.println(Arrays.toString(v));


    }
    static void fun(int  ...v){//to print array of integers we use ...v
        System.out.println(Arrays.toString(v));

    }
}
