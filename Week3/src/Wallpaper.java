//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.Scanner;

public class Wallpaper {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Task 1: Print out 3 popular styles
		/**************** YOUR CODE HERE (Task 1) *******************/
		System.out.println("=== Welcome to Customized Wallpaper System ===");
		System.out.println("We have 3 popular styles here:");
		System.out.println("=== Style 1 ===");
		//put your code here
		int i,j, n=5;
		for(i=1; i<=n; i++){//row
			for(j=1; j<=i; j++) { //col
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("=== Style 2 ===");
		//put your code here
		for(i=1; i<=n; i++){//row
			for(j=1;j<=n;j++) {
				if(j>=i) {
					System.out.print("_");
				}else {
					System.out.print(" ");
				}
				System.out.print(" ");
			}
			System.out.println();
		}
		
		System.out.println("=== Style 3 ===");
		/**************** YOUR CODE HERE (Task 1) *******************/

		for (i = 1; i <= n; i++) { 
            for (j = 1; j <= n; j++) {
				if (j > i){
					System.out.print("_ ");
				}else {
					System.out.print(j + " ");
				}
            }
            System.out.println(); // ขึ้นบรรทัดใหม่เมื่อจบ 1 แถว
        }

    //     for (i = 1; i <= n; i++) { // Loop สำหรับแถว
    //         for (j = 1; j <= n; j++) { // Loop สำหรับคอลัมน์
    //             System.out.print(i + "," + j + " "); // พิมพ์ค่าตำแหน่งในรูปแบบ i + j
    //         }
    //         System.out.println(); // ขึ้นบรรทัดใหม่เมื่อจบ 1 แถว
    //     }
    // }
//	}
		/************************************************************/
		
		
		//Task 2: Get the size, style and symbol from users and print the output

		int totalBill = 0; //มาเก็บไว้
		boolean stopProgram = false;
		while(!stopProgram){
			System.out.print("Please choose your style (-1 to quit): ");
            int style = in.nextInt();

            if (style == -1) { // ถ้าผู้ใช้เลือก -1 ให้ออกจากโปรแกรม
                System.out.println("Bye");
                System.out.println("Total Bill: " + totalBill);
                stopProgram = true;
                break;
            }
			System.out.print("Please choose your style: ");
			System.out.print("Size: ");
			int size = in.nextInt();
			System.out.print("Symbol: ");
			char symbol = in.next().charAt(0);

			/**************** YOUR CODE HERE (Task 2) *******************/
			System.out.println("Please choose your style: ");
			switch (style) {
				case 1:
					for(i=1; i<=size; i++){//row
						for(j=1; j<=i; j++) { //col
							System.out.print(j+" ");
						}
						System.out.println();
					}
						break;
				case 2:
					for (i = 1; i <= size; i++) {
						for (j = 1; j <= size; j++) {
							if (j >= i) {
								System.out.print(symbol + " ");
							} else {
								System.out.print("  ");
							}
						}
						System.out.println();
					}
					break;
				case 3:
					for (i = 1; i <= size; i++) {
						for (j = 1; j <= size; j++) {
							if (j > i) {
								System.out.print(symbol + " ");
							} else {
								System.out.print(j + " ");
							}
						}
						System.out.println();
					}
					break;
			
				default:
					System.out.println("Invalid style. Please choose between 1, 2, 3, or -1.");
						continue; // ข้ามส่วน Task 3 ถ้า style ไม่ถูกต้อง
			}
			/************************************************************/
		

		//Task 3: Bill the user
		/**************** YOUR CODE HERE (Task 3) *******************/
            // Task 3: คำนวณค่าใช้จ่าย
            switch (style) {
                case 1:
                    totalBill += 100; // Style 1 ราคา 100
                    break;
                case 2:
                    totalBill += 200; // Style 2 ราคา 200
                    break;
                case 3:
                    totalBill += 300; // Style 3 ราคา 300
                    break;
            }
        }
    }
}