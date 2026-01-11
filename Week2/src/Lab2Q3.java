

//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.Scanner;

/*Task 3: สร4าง class Lab2Q3 ในไฟลB Lab2Q3.java ใน main method เขียนโปรแกรมคำนวณราคาสVวนลดตามยอดใช4จVาย เกณฑB
สVวนลดดังตVอไปนี้
• หากราคาต่ำกวVา 50 (เชVน [0, 50)) จะไมVมีสVวนลด
• หากราคาอยูVในชVวง [50, 100) ลูกค4าจะได4รับสVวนลด 5%
• หากราคาอยูVในชVวง [100, 1000) ลูกค4าจะได4รับสVวนลด 10%
• หากราคามากกวVาหรือเทVากับ 1,000 (เชVน [1,000, inf)) ลูกค4าจะได4รับสVวนลด 20%
โดยเฉพาะโปรแกรมจะได4รับยอดใช4จVายจากลูกค4ากVอน จากนั้นจะคำนวณราคาที่ลูกค4าต4องจVายตามเกณฑBสVวนลดข4างต4น จากนั้นจะพิมพB
ราคาสุดท4าย ตัวอยVางเชVน หากยอดใช4จVายเทVากับ 150 ลูกค4าจะได4รับสVวนลด 10% ราคาที่ลดแล4วคือ 150 - (150 * (10/100)) หาก
ยอดใช4จVายเป`น 29 ก็ไมVมีสVวนลดและราคายังเป`น 29 ในโจทยBข4อนี้สามารถสมมติได4วVาอินพุตเป`นตัวเลขที่มากกวVาหรือเทVากับ 0 เสมอ */

//Name: Wish Nakthong
//ID: 6787074
//Section: 2


public class Lab2Q3 {
	public static void main(String[]agrs) {
		Scanner kb = new Scanner(System.in);
		
		System.out.println("Type you cost");
		Double amount = kb.nextDouble();
		
		if (amount >= 50 && amount < 100) {
			amount =  amount - (amount * 5 / 100); //ลด5%
		}else if (amount >= 100 && amount < 1000){
			amount =  amount - (amount * 10 / 100); //ลด10%
		}else if (amount >= 1000 ){
			amount =  amount - (amount * 20 / 100); //ลด20%
		}
		
		System.out.printf("%.1f%n", amount); // ทศนิยม 1 ต่ำแหน่ง
		
	}
}
