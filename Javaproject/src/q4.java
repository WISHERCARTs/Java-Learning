public class q4 {
    public static void main(String[] args) {
        // การแปลงชนิดข้อมูล(Type casting) 2แบบ แบบจาก bigมาsmall(manual) กับ smallมาbig(automatic)

        
        //แบบที่1
        // int numInt = 20; //สร้างตัวแปรมาเก็ค่าก่อน
        // double numDouble = numInt; //แปลงค่าจากเล็กไปใหญ้โดยสร้างตัวแปรใหม่มาเก็บค่า 
        // System.out.println(numInt); 
        // System.out.println(numDouble);
        
        //แบบที่2
        double numDouble = 20.00; //แปลงค่าจากใหญ่ไปเล็กโดยสร้างตัวแปรใหม่มาเก็บค่า
        int numInt = (int)numDouble; //สร้าง type,()ข้างหน้า เพื่อระบุว่านำมาค่ามาเข้าตัวแปรใหม่
        System.out.println(numDouble); 
        System.out.println(numInt);
        System.out.println();
       
        
    }
}
