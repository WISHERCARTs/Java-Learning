public class q5 {
    // ******************** รู้จักกับ String ********************************
    public static void main(String[] args) {
    /*
    String คือ ชนิดข้อมูลที่เก็บชุดข้อความ
    symbol = ""

    char เก็บตัวอักษรคัวเดียว
    symbol = ''

    char เรียงต่อกัน --> String
     */
    

    String a="ABC",c="1000";
    char b='W';
    //d=c+50; //"1000"+50" มันคือการนำข้อความมาต่อกัน

    int e;
        // *** String -->Int ***
        e = Integer.parseInt(c); //คำสั่ง parseInt เพื่อแปลงเป็น Int
        e=e+50; //คำนวณเลข 1000+50
        
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        //System.out.println(d);
        System.out.println(e);
        


        // *** String => Double ***
        double f=Double.parseDouble(c); //ชื่อของ class ตามด้วย medthod
        f=f+3.55;
        System.out.println(f);

        // *** String => Double ***
        int num1 = 100;
        String age = String.valueOf(num1); //ชื่อของ class ตามด้วย medthod (แปลงทุกอย่างให้เป็น String สะ)
        System.out.println(age);
    }

}
