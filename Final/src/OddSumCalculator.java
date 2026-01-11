import java.util.Scanner;

public class OddSumCalculator {

    // ✅ Recursive method: ผลรวมของเลขคี่จาก 1 ถึง n
    public static int sumOdd(int n) {
        if (n <= 0) return 0;           // base case: น้อยกว่าหรือเท่ากับ 0 ไม่มีอะไรให้รวม

        if (n % 2 == 0) return sumOdd(n - 1); // ถ้าเป็นเลขคู่ → ลดลง 1 ให้เป็นคี่

        return n + sumOdd(n - 2);       // บวก n แล้วเรียกซ้ำข้ามลงไปเลขคี่ตัวก่อนหน้า
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // รับค่าจากผู้ใช้ 2 ครั้งเพื่อทดสอบ
        for (int i = 0; i < 2; i++) {
            System.out.print("Enter a number: ");
            int n = scanner.nextInt();

            int sum = sumOdd(n);
            System.out.println("Sum of odd numbers from 1 to " + n + " is: " + sum);
        }

        scanner.close();
    }
}
