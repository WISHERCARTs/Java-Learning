

//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.Scanner;

public class Lab2Q2 {
	public static void main(String[]agrs) {
		Scanner kb = new Scanner(System.in);
		
		System.out.println("Type you numbers coin");
		int amount = kb.nextInt();
		
		 // คำนวณจำนวนเหรียญแต่ละประเภท
        int coins10 = amount / 10; // จำนวนเหรียญ 10 บาท
        amount = amount % 10;     // เงินที่เหลือหลังจากใช้เหรียญ 10 บาท
        
        int coins5 = amount / 5; // จำนวนเหรียญ 5 บาท
        amount = amount % 5;     // เงินที่เหลือหลังจากใช้เหรียญ 5 บาท
        
        int coins1 = amount;
		
     // แสดงผลลัพธ์
        System.out.println("10: " + coins10);
        System.out.println("5: " + coins5);
        System.out.println("1: " + coins1);
        
		
	}
}
