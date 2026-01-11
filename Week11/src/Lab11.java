//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


    
public class Lab11 {
	public static int balance = 3000;
	
	//------------Task2----------//                  V-------------++
	public static void withDraw(int amount) throws Exception { // มีการใช้ throw แต่ยังไม่ได้ระบุว่า อาจโยน Exception ออกไป --> throws Exception ที่หัว method ด้วย
		//---Put your code here---//
		if (amount<0) {
			throw new NegativeAmountException("You must enter amount > 0");
		} else if (amount>balance) {
			throw new InsufficientBalanceException("Insufficient amount to withdrac w");
		}
	   
		
		
		//-------------------------//
	    balance -= amount;
	    System.out.println("withdraw: "+amount);
	    System.out.println("balance: "+balance);
	    
	}
	
	public static void main(String[] args) {
		
		//--------------Task1--------------//
		//task1.1
		try {
			System.out.println(3/0);
		}catch(Exception e) {
			System.out.println("Cannot divide by 0");
		}
		
		
		//task1.2
		int x;
		Scanner reader = new Scanner(System.in);
        System.out.print("Enter number: ");
        try {
        	x = reader.nextInt();   //possibly run-time error 
        	
        } catch (InputMismatchException e) {
        	System.out.println("Exception occurred.");
        }
		//task1.3
        try {
        	String[] list = {"$123", "456"}; 
        	double amount = Double.parseDouble(list[0]);
        	System.out.println("The amount at index 2 " + amount);
        } catch (ArrayIndexOutOfBoundsException e) {
        	System.out.println("Index out of bounds.");
        } catch (NumberFormatException e) {
        	System.out.println("Number format exception");
        } finally {
        	System.out.println("Program Ended");
        }
	        
		
		
		//--------------Task2--------------//
		
        try {
			int balance = 3000;
			Scanner reader2 = new Scanner(System.in);
	        System.out.print("Enter amount: ");
	        int bal = reader2.nextInt(); 
	        withDraw(bal);
	        
		}catch (Exception e){
			e.printStackTrace();
			
		}
	}
}