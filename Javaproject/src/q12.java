import java.util.Scanner;
public class q12 {
    public static void main(String[] args) {
        // if statement
        Scanner kb = new Scanner(System.in);
        System.out.println("type you age : ");
        
        int age = kb.nextInt();

        // if(age>=15){
        //     System.out.println("Mr or Mrs");
        // }else{
        //     System.out.println("Boy or girl");
        // }
        // // ทำนอกเพื่อถ้าข้างใน if เป็นเท็จจะออกมาข้างนอกเพื่อจบโปรแกรมเลย
        // System.out.println("END");


        // วิธีใส่ not
        // if(!(age>=15)){
        //     System.out.println("Mr or Mrs");
    // ******************** if elseif else********************************


        if(age>=15 && (age)<20){
            System.out.println("highschool");
        }
        else if(age>=20  && (age)<30){
            System.out.println("undergrade");    
        }
        else if(age>=30  && (age)<40){
            System.out.println("Working");
        }
        else if(age>=40 && (age)<60){
            System.out.println("Working older");
        }
        else if(age>=60){
            System.out.println("Babyboomer");
        }
        else {
            System.out.println("Not Found you age!!!");
        }
        System.out.println("END");

        // ความรู้ที่ได้ ----> ได้ใช้ if , else if , && , || , ! 
    }
}
