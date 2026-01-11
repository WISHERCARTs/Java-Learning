

import java.util.Scanner;

//Name: Wish Nakthong
//ID: 6787074
//Section: 2

/*เขียนโปรแกรมรับและพิมพBน้ำหนักและสVวนสูงเฉลี่ยของนักเรียนสี่คน โดยโปรแกรมเริ่มแรกจะรับน้ำหนัก (กก.) ของนักเรียนสี่คน
จากนั้นจึงรับสVวนสูง (เป`นซม.) ของนักเรียนสี่คน หลังจากนั้นจะคำนวณคVาเฉลี่ยของน้ำหนักและสVวนสูง แล4วพิมพBผลลัพธBออกมาดังน*/


public class Lab2Q1 {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        double[] weights = new double[4];
        double[] heights = new double[4];
        
        System.out.println("Enter you weight");
        for (int i = 0 ; i < 4 ; i++) {
        	System.out.println(i);
        	weights[i] = kb.nextDouble();
        }
        	
        System.out.println("Enter you height");
        for (int j = 0 ; j < 4 ; j++) {
            System.out.println(j);
            heights[j] = kb.nextDouble();
        }
        
        double totalweights = 0;
        double totalheights = 0;
        for (int i = 0 ; i < 4 ; i++ ) {
        	totalweights += weights[i];
        	totalheights += heights[i];
        	
        }
        double average_weights = totalweights / 4;
        double average_heights = totalheights / 4;
        
        System.out.println("The average weight is " + average_weights+" kg.");
        System.out.println("The average height is " + average_heights+" cm.");

    }
}
