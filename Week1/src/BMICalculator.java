//Name: Wish Nakthong
//ID: 6787074
//Section: 2



import java.util.Scanner;

/*Challenge Bonus (Optional): โจทย์นี้เหมาะสำหรับการฝึกทักษะเรื่อง Fundamental Data Types และ
การใช้ Decision Making ใน Java

CH 1: สร้าง class BMICalculator และ save ไฟล์ชื่อ BMICalculator.java
ใน main method เขียนโปรแกรมรับค่าน้ำหนัก (ในหน่วยกิโลกรัม) และส่วนสูง (ในหน่วยเมตร) จากผู้ใช้
จากนั้นคำนวณ BMI โดยใช้สูตร: BMI = weight / (height * height) และแสดงผลลัพธ์ BMI และระบุว่าผู้ใช้
อยู่ในหมวดหมู่ใด: Underweight (ต่ำกว่ามาตรฐาน), Normal weight (มาตรฐาน), Overweight (ท้วม),Obesity (อ้วน) */ 

public class BMICalculator {
	public static void main(String[]agrs) {
		Scanner kb = new Scanner(System.in);
		System.out.println("Type your weight");
		Double weight = kb.nextDouble();
		System.out.println("Type your height");
		Double height = kb.nextDouble();
		Double BMI = weight/(height*height);
		
		System.out.println("ผลลัพธ์ของโปรแกรม:");
        System.out.printf( "Your BMI is "+"%.2f%n",BMI);
        
        if(BMI<18.5) {
        	System.out.println("Underweight");
        }else if(BMI < 24.9) {
        	System.out.println("Normal weight");
        }else if(BMI < 29.9) {
        	System.out.println("Overweight");
        }else {
        	System.out.println("Obesity");
        }
        
        
	}
}
