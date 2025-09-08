public class scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        String s = "sandy";
        //anything initialized outside scope cant be initializes inside but can be used or  to change value and initialized inssdie can initialized outside but cant used outside or modify value..
        //block-scope
        {
            a = 30;//we reaasign the value of original ref variable
            int c = 20;//value initialized in block will remain in-block cant print outside or use it outside.
            System.out.println(c);//only used inside block
            s = "sri";//changes value
        }
        System.out.println(a);//op will be 30
        System.out.println(s);//op sri.

        //scope method
        //system.out.ptintln(marks)it will show error bcoz arguments in random function cant be accessed in main function

        //scoping in for-loops
        for (int i = 0;i<4;i++){
            System.out.println(i);
            int num = 10;
            //int a = 5;//error bcoz already initialized outside block only use it inside block;
            a=10;
        }
        System.out.println(a);
        //system.out.println(i) error i cant be accessed outside for loops
    }
    static void random(int marks){
        int num = 67;
        System.out.println(num);
        //System.out.println(a);it will show error bcoz values in main function cant be accessed in function random.
    }
}
