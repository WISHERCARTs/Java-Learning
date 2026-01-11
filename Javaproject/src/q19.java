import java.util.Scanner;

public class q19 {
    // ***** โปรแกรมแปลงอุณหภูมิ ******
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        // System.out.println("Type temperature(F) = ");
        // float fahren = kb.nextFloat();
        // float  cel = (fahren-32)*5/9;
        // System.out.println(fahren+" F = "+ cel + " C");

        System.out.println("Type temperature(C) = ");
        float cel = kb.nextFloat();
        float fahren = ((cel*9)/5)+32;
        System.out.println(cel+" C = "+ fahren + " F");
    }
    
}