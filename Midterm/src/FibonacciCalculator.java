

//Wish Nakthong
//6787074
//sec2

import java.util.Scanner;

public class FibonacciCalculator {
  public static void main(String [] args) {
      
      
  Scanner input = new Scanner(System.in);
  


  while (true) {
      System.out.println("Enter numbers (Enter -1 to stop):");
      int nn = input.nextInt();
      if(nn == -1) {
          break;
      }
      int f0 = 0;
      int fn = 1;
      int tt = 0;
      if (nn == 0) {
          System.out.println(0);
      }else if(nn == 1) {
          System.out.println(1);
      }else {
          for(int i =2;i<nn;i++) {
              tt = f0+fn;
              f0 = fn;
              fn = tt;
              
              //System.out.println(fn);
              
          }
          int F;
          F = fn+f0;
          System.out.println(nn + " : " + F);
          
      }


  }
  }
}