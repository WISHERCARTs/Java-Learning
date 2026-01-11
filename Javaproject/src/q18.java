import java.util.Scanner;

public class q18 {
    // Program แปลง พศ เป็น คศ
    public static void main(String[]agrs){
            
        Scanner kb = new Scanner(System.in);
        System.out.println("Type you number(Bhudist)");
        int number = kb.nextInt();

        int result = (number - 543);
        System.out.println(number + " chage to Chis = "  +result );
    }
}
