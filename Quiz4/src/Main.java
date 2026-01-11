import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String text = "hello world hello java set map java";

        // เรียกใช้เมธอดจาก WordCounter เพื่อนับคำไม่ซ้ำ
        Set<String> str = WordCounter.wordCounter(text);

        // แสดงจำนวนคำที่ไม่ซ้ำ
        System.out.println("คำที่ไม่ซ้ำทั้งหมด: " + str.size() + " คำ");

        // แสดงคำทั้งหมดที่พบ (แต่ไม่ซ้ำ)
        System.out.println("คำที่พบ:");
        for (String a : str) {
            System.out.println(a);
        }
    }
}
 