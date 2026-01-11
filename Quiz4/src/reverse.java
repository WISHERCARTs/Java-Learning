
public class reverse {
	
	 // เมธอดสำหรับ reverse string ด้วย recursion
	private static String reverse(String s) {
		
		// 🔹 base case: ถ้ายาว 0 หรือ 1 ตัว → คืนค่าเดิมได้เลย
		if (s.length() <= 1) {
			return s;
		}
		// 🔹 recursive case: reverse(ส่วนที่เหลือ) + ตัวแรก
		return reverse(s.substring(1)) + s.charAt(0);
		
	}
	   
	 // นับผลรวมจาก index ปัจจุบัน (ด้านหลัง) มายัง index 0
	public static int  sumArray(int[] in, int index) {
		if (index == 0) {
			return in[0]; // base case: เลยหัว array ไปแล้ว
		}
		
		// รวมค่าที่ตำแหน่งปัจจุบัน + ที่เหลือ
		return in[index] + sumArray(in, index - 1 );

	}
	
	public static void main(String[]args) {
		System.out.println(reverse("hello"));   // Output: "olleh"
		System.out.println(reverse("Java123")); // Output: "321avaJ"
		
		//new main of sumArray 
		int[] i = {50,20,80};
		System.out.println(sumArray(i, i.length-1));
	}
}
