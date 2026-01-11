

public class Programmer extends Employee { 


    // class ลูกของ Employee (ตัวอะไรที่เป็นแม่ จะไหลเข้าหาลูก)

    // // Medthod
    // public void showProgrammer(){ //เรียกใช้ตัว medthod จาก class แม้ไป class ลูก ผ่านการ extend หรือ การสืบทอด
    //     setSalary(40000.0);
    // }
    // public String skill = "JAVA C#";
    
    // public Programmer(String name,Double salary){
    //     super(name,salary); //เพื่อเรียกใช้ constructer ของแม่ //ต้องเรียกใช้ก่อน บรรทัดอื่น
    //     System.out.println("I'm programmer"); // เพื่อ check ว่า ทำตำแหน่งอะไร แผนกอะไร
        
    // }



    //overloading medthod
    public void skill(){
        System.out.println("no skill");
    }
    // public void skill(String language){
    //     System.out.println("skill = " + language);
    // }
    // public void skill(String l1,String l2){
    //     System.out.println("skill = " + l1 + " " + l2);
    // }

    //overloading method ทำให้ไม่ต้องทีละอันแบบข้างบน ที่ // ไว้
    // methods อยุ่ class ไหนก็ได้ 

    public void skill(String...language){
        for (int i = 0; i<language.length; i++){
            System.out.println("Skill = " + language[i]);
        }
    }

    // override
    // public void bonus() {
    //     System.out.println("Bonus = 20%");
    // }

    public void bonus() {
        System.out.println("Bonus = 10%");
    }
}
