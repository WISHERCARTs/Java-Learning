
public class RecursionUtil {
	int sumEven;
	String reverseString;
	
	public static int sumEven(int n) {
		if (n < 2) return 0; // base case: ต่ำกว่า 2 ไม่มีเลขคู่ให้บวก
		if (n % 2 != 0) n--; // ถ้าเป็นเลขคี่ ลดลงให้เป็นเลขคู่
		 
		return n + sumEven(n - 2); // เรียกตัวเองแบบลดลงทีละ 2
	}
	
	// ✅ เมธอดกลับข้อความแบบ recursive
    public static String reverseString(String str) {
        if (str.isEmpty()) return ""; // base case: ถ้า string ว่าง ให้คืนค่าว่าง

        // แยกตัวแรก แล้วต่อกับ reverse ของส่วนที่เหลือ
        return reverseString(str.substring(1)) + str.charAt(0);
    }
    
	
	public static void main(String[]agrs) {
		// ======== Task01 ==========
        System.out.println("Sum of even numbers up to 6: " + sumEven(6));  // 2+4+6 = 12
        System.out.println("Sum of even numbers up to 7: " + sumEven(7));  // 2+4+6 = 12

        // ======== Task02 ==========
        System.out.println("Reversed String of \"world\": " + reverseString("world")); // dlrow
        System.out.println("Reversed String of \"hello\": " + reverseString("hello")); // olleh
	}
}
