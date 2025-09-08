public class shadowing {
    static int x = 90;//can be used in entire block

    public static void main(String[] args) {
        System.out.println(x);//90
        int x=60;//shadowing using two variables in same name.//90 will be shadowed(higher level shadowed)
        System.out.println(x);//60 local scope
        fun();


    }
    static void fun(){
        System.out.println(x);
    }
}
