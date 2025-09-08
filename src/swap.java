public class swap {
    public static void main(String[] args) {
        //swap two no  //pass by value - primitive
        int a = 10;
        int b = 20;
        swap(a, b);
        System.out.println(a + "" + b);


    }

    static void swap(int num1, int num2) {//if e give a,b it will not access here only in upper main function accessed
        int temp = num1;
        num1 = num2;
        num2 = temp;
    }
}

