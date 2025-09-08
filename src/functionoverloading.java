public class functionoverloading {
    public static void main(String[] args) {
        fun(10);
        fun("sandy");
        sum(10,20,30);
        sum(10,20);
    }
    static int sum(int a,int b){
        return a+b;
    }
    static int sum(int a,int b,int c){
        return a+b+c;
    }
    static void fun(int a){ //when 2 or more function have same name ,different data type  and diff no of arguments can alsoand arguments mus be different always.known function overloading
        System.out.println(a);
    }
    static void  fun(String name){
        System.out.println(name);
    }
}
