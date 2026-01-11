// LetterPrinter.java

    //ออกแน่ๆไอเชี้ยนี่
public class q23 {
    public static void main(String[] args) {
        int i = 1; // ตัวนับแถวเริ่มที่ 1
        while (true) { // ลูปทำงานไปเรื่อยๆ
            for (int j = 1; j <= 4; j++) { // ลูปสำหรับคอลัมน์
                System.out.print(i + "" + j + " "); // พิมพ์ค่าตำแหน่ง
            }
            System.out.println(); // ขึ้นบรรทัดใหม่เมื่อจบแถว
            i++; // เพิ่มค่าตัวนับแถว
        }
    }
}
