import java.util.Scanner;
public class q13 {
    // ***** if ซ้อน if ******

  public static void main(String[] args) {
    Scanner kb = new Scanner(System.in);
    System.out.println("Type you age : ");
    int age = kb.nextInt();
    
    if(age<=15){
      if (age == 15) {
        System.out.println("Year 9");
      } else if (age == 14){
        System.out.println("Year 8");
      } else if (age == 13){
        System.out.println("Year 7");
      } else {
        System.out.println("prepschool");
      }
    } else {
      System.out.println("Highschool");
    }
  }
}