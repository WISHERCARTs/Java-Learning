package Week2;

/*Challenge Bonus (Optional):
สร4าง class ChallengeLab2 ในไฟลB ChallengeLab2.java ใน main method เขียนโปรแกรมที่ใช4คำสั่ง switch-case เพื่อเลือก
การดำเนินการทางคณิตศาสตรBที่จะใช4กับตัวเลขอินพุตสองตัวโดยโปรแกรมแรกจะได4รับหมายเลขสองหมายเลขจากผู4ใช4 จากนั้นจะ
โปรแกรมจะขอให4ผู4ใช4ระบุตัวเลขระหวVาง 1-4 ซึ่งเป`นทางเลือกสำหรับการดำเนินการทางคณิตศาสตรB:
1 = การบวก (เชVน n1+n2)
2 = การลบ (เชVน n1-n2)
3 = การคูณ (เชVน n1*n2)
4 = การหาร (เชVน n1/n2)
สมมติวVาผู4ใช4ปäอน 13 และ 5 สำหรับตัวเลข และ 4 สำหรับการดำเนินการทางคณิตศาสตรB โปรแกรมพิมพBออกมา 2.60 ซึ่งเป`นผลมา
จาก 13/5 หากผู4ใช4ปäอนตัวเลขอื่นๆ เชVน -5, 8, 42 โปรแกรมจะพิมพB "Invalid operation"*/

//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.Scanner;

public class ChallengeLab2 {
	public static void main(String[]agrs) {
		Scanner kb = new Scanner(System.in);
		
		// รับตัวเลขสองตัวจากผู้ใช้
        System.out.print("ผู้ใช้ใส่ค่า: ");
        double num1 = kb.nextDouble();  // double สำหรับรองรับผลหาร
        System.out.print("ผู้ใช้ใส่ค่า: ");
        double num2 = kb.nextDouble();
		
        System.out.println("Select operation:");
        System.out.println("1 = Addition (+)");
        System.out.println("2 = Subtraction (-)");
        System.out.println("3 = Multiplication (*)");
        System.out.println("4 = Division (/)");
        int operation = kb.nextInt();  // รับค่าเลือกการดำเนินการ
		

        switch (operation) { //อ่านง่ายและเป็นระเบียบเมื่อเปรียบเทียบกับการใช้ if-else และ เกี่ยวกับค่าคงที่
            case 1:
                System.out.println("ผลลัพธ์ของโปรแกรม: " + (num1 + num2));
                break;
            case 2:
                System.out.println("ผลลัพธ์ของโปรแกรม: " + (num1 - num2));
                break;
            case 3:
                System.out.println("ผลลัพธ์ของโปรแกรม: " + (num1 * num2));
                break;
            default:
            	System.out.print("ผลลัพธ์ของโปรแกรม: "
            			+ "Invalid operation");
           
        }	
	}
}
