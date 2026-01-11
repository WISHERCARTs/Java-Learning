import java.util.Scanner;  
public class q15 {
    public static void main(String[] args) {
        /*
        🚀 พัฒนาต่อไป
        💡 ไอเดียเพิ่มเติมให้ฝึก:
        เปรียบเทียบตัวเลข 3 ตัว:

        เพิ่ม number3 และหาค่ามากที่สุด
        ตรวจสอบจำนวนคู่หรือคี่

        บอกได้ว่าตัวเลขใดเป็นจำนวนคู่หรือคี่
        การตรวจสอบข้อผิดพลาด:

        หากผู้ใช้กรอกข้อมูลที่ไม่ใช่ตัวเลข ให้แสดงข้อความแจ้งเตือน
        */

        Scanner a = new Scanner(System.in);

        System.out.println("First Number");
        int number1 = a.nextInt();
        System.out.println("Second Number");
        int number2 = a.nextInt();
        System.out.println("Third Number");
        int number3 = a.nextInt();

        // หาค่าสูงสุดและต่ำสุด
        int max = (number1 > number2) ? (number1 > number3 ? number1 : number3) : (number2 > number3 ? number2 : number3);
        int min = (number1 < number2) ? (number1 < number3 ? number1 : number3) : (number2 < number3 ? number2 : number3);

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

        a.close();
    }
}
