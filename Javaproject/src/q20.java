import java.util.Scanner;
public class q20 {
    public static void main(String[] args) {
        // ***** Switch case ******
        Scanner kb = new Scanner(System.in);

        System.out.println("Type number month");
        int month = kb.nextInt(); //String panic = kb.nextLine();  สามารถใช้อันไหนก็ได้ ลองดูๆ   
        String name; // ใส่ไปเพื่อเขาแทนค่าตัวแปร ด้านล่าง ถ้าไม่มี บรรทัดนี้ก็ = ด้านบน 

        // if(month==1){
        //     System.out.println("January");
        // }else if(month == 2){
        //     System.out.println("Febuary");
        // }else if(month == 3){
        //     System.out.println("March");
        // }else if(month == 4){
        //     System.out.println("April");
        // }else{
        //     System.out.println("other month");
        // }
        // System.out.println("January");


        // if(month==1){
        //     name = "January";
        // }else if(month == 2){
        //     name = "Febuary";
        // }else if(month == 3){
        //     name = "March";
        // }else if(month == 4){
        //     name = "April";
        // }else{
        //     name = "other month";
        // }
        // System.out.println(name);

        switch (month) { // month คือ ตัวแปรที่เราตรวจสอบ          ใช้กรณีมี == ถึงใช้ได้
            case 1:
                name = "January";
                break;
            case 2:
                name = "Febuary";
                break;
            case 3:
                name = "March";
                break;
            case 4:
                name = "April";
                break;
            default:
                name = "other month";
                break;
        }
        System.out.println(name);
    }
}
    