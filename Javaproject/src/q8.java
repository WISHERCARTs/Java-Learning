public class q8 {
    public static void main(String[] args) {
            // ******************** ตัวดำเนินการเปรียบเทียบ ********************************

        // true  / false

        /*
                AND && => และ
                OR ||  => หรือ
                NOT !  => ไม่(ตรงกันข้าม)
        */

        int a=20,b=20;

        boolean c=(a==b); //เก็บสถานะของการเปรียบเทียบไว้ที่ c //false
        boolean d=(a<b); //true

        // System.out.println(a==b); // false
        // System.out.println(c);
        // System.out.println(a+ "มีต่าเท่ากับ " +b+ "หรือไม่ ? = "+(a==b)); //การทำผสม
        // System.out.println(a!=b);
        // System.out.println(a>=b);
        // System.out.println(a<=b);
        System.out.println((c&&d));
        System.out.println((a==b) && (a<=b));
        System.out.println(c || d);
        System.out.println(d);
        System.out.println();






    }
}
