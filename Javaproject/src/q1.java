public class q1 {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        System.out.println(a);//Global variable
        
        {
            int c = 300;
            System.out.println(c); //local variable
        }
        
        System.out.println(b);
        System.out.println("Hello,\nWorld!");
        System.out.println();

        System.out.println("This is normal output.");
        System.err.println("This is an error message.");
    }
}