import java.util.Scanner;
public class q16 {

    public static void main(String[] args) {
        // เขียนโปรแกรมหาคู่-คี่
        Scanner a = new Scanner(System.in);
        System.out.println("Type number 1 = ");
        int number1 = a.nextInt();
        System.out.println("Type number 2 = ");
        int number2 = a.nextInt();

        String result ="";

        // if(number1 % 2 == 0) {
        //     System.out.println(number1 +" is even");
        // }else{
        //     System.out.println(number1 + " is odd");
        // }if(number2 % 2 == 0) {
        //     System.out.println(number2 +" is even");
        // }else{
        //     System.out.println(number2 + " is odd");
        // }

        result = number2 % 2 == 0 ? number1 + " is even" : number1 + " is odd" ;
        System.out.println(result);
 
        a.close();
    }
}