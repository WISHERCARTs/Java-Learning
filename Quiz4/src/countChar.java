// substring(1) //ใช้ ลบString ตัวแรก และ ไม่ได้ return ค่าอะไรออกมา 
public class countChar {
	
	public static int CountChar(String str, char ch) {
		
		// 🔹 Base case: ถ้า str ว่าง → return 0 (ไม่มีอะไรให้เช็คแล้ว)
		if (str.length() == 0) { // str.isEmpty()	
			return 0;
		}
		
		// 🔹 ตรวจตัวอักษรตัวแรก (charAt(0)) แล้วเรียกซ้ำกับ substring ที่เหลือ
		if (str.charAt(0) == ch) { // ถ้าเป็น String ต้องเปน .equals
			// ถ้าเท่ากัน → นับ 1 แล้วเช็คต่อที่เหลือ
			return 1 + CountChar(str.substring(1), ch);
		} else {
            // ถ้าไม่เท่ากัน → ไม่เพิ่ม แต่ยังเช็คต่อ
			return CountChar(str.substring(1), ch);
		}
		
		
	}
	
	public static void main(String[]args) {
		 System.out.println(countChar.CountChar("banana", 'a')); // Output: 3
	     System.out.println(countChar.CountChar("hello", 'l'));  // Output: 2
	     System.out.println(countChar.CountChar("java", 'x'));   // Output: 0
	}
}
