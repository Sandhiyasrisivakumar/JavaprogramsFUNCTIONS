public class passingexample {
    public static void main(String[] args) {
        String name = "sandy";
        greet(name);//copy of name is passed here which is given as naam there.
    }
    static void greet(String naam){
        System.out.println(naam);
    }

}
