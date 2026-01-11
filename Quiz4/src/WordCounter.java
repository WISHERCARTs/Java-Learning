import java.util.Set;       // ใช้ Set interface
import java.util.TreeSet;
// import java.util.HashSet;   // ใช้ HashSet สำหรับเก็บคำไม่ซ้ำ

public class WordCounter {

    // เมธอดแบบ static ที่รับ String แล้วคืน Set ของคำที่ไม่ซ้ำ
    public static Set<String> wordCounter(String s) {
        String[] str = s.split(" ");           // แยกคำด้วย space ได้เป็น array
        Set<String> st = new TreeSet<>();      // สร้าง Set เพื่อเก็บคำแบบไม่ซ้ำ

        for (String a : str) {
            st.add(a);                         // เพิ่มคำเข้า Set (ซ้ำจะไม่ถูกเพิ่ม)
        }

        return st;                             // คืน Set ที่มีแต่คำไม่ซ้ำ
    }
}
