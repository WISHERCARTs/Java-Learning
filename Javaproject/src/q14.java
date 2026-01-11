import java.util.Scanner;
public class q14 {
    public static void main(String[] args) {
        // ***** โปรแกรมเปรียบเทียบตัวเลข ******
        /*📝 ตัวอย่างโปรแกรมเปรียบเทียบตัวเลข 2 ตัว
            1. เป้าหมายของโปรแกรม
            รับค่าตัวเลข 2 ตัวจากผู้ใช้
            เปรียบเทียบว่า:
            ตัวเลขที่ 1 มากกว่าตัวเลขที่ 2 หรือไม่
            ตัวเลขที่ 2 มากกว่าตัวเลขที่ 1 หรือไม่
            ตัวเลขทั้งสองตัวเท่ากันหรือไม่ */
        Scanner a = new Scanner(System.in);

        System.out.println("First Number"); 
        int number1 = a.nextInt();
        System.out.println("Second Number");
        int number2 = a.nextInt();

        //เปรียบเทียบ

        if(number1 > number2) {
            System.out.println(number1 + " is greater than " + number2);
        }else if(number2 > number1) {
            System.out.println(number2 + " is greater than " + number1);
            
        } else {
            System.out.println("Both numbers are equal.");
        }
        

        // End program
        a.close();
        
    }
}
