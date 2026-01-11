/* 
import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
    }
    //รับต่าจากแป้นพิมพ์ input อะ
    // ข้อมูลแบบไหน? ตัวเลข integer , float ,long , double , ข้อความ String
    // ข้อความทำอะไร
    // ข้อความแบบตัวเลข --> ตำนวณได้ // ตำนวณไม่ได้

    // ประกาศใช้งาน Class | new
    Scanner sc=new Scanner(System.in);
    String name=sc.nextLine(); // รับค่า String จาก user(keyboard) ---> name

    System.out.println(name); //แสดงข้อตวามที่พิมพ์

}
*/
import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        // ประกาศใช้งาน Scanner
        Scanner sc = new Scanner(System.in);

        // รับค่าข้อความจากผู้ใช้
        System.out.print("กรุณาป้อนข้อความ: ");
        String  ringname = sc.nextLine(); // รับค่า String จาก user (keyboard)

        // แสดงข้อความที่พิมพ์
        System.out.println(name);

        // ปิด Scanner
        sc.close();
    }
}
