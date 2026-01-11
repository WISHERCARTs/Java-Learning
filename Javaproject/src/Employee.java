class Employee { // เรื่อง final ถ้า สมมุติใส่ class แม่ จะทำให้ลูกเป็นหมัน ทำให้ไม่มี subclass ได้
    // Attribute
    private String id;
    private String name;
    private Double salary; // เปลี่ยน salary เป็น Double

    //static Attribue เมื่อกำหนดเป็น static ไม่ต้องสร้าง object ขึ้นมาก่อน
    static int minSalary = 12000;

    //Default constructor
    public Employee(){
        
    }

    public Employee(String id, String name){
        
    }

    //Multiple constructer
    public Employee(String name, double salary){
        // this.id = id;
        this.name = name;
        this.salary = salary;
        displayEmployee(); // เพื่อที่ class ลูก จะได้ไม่ต้องเรียกใฃ้อีกที // เอาเฉพาะ object ของตัวเอง
    }
    // Setter //Medthod
    public void setID(String ids) {
        this.id = ids;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(Double salary) { // รับค่าเป็น Double
        this.salary = salary;
    }

    // Display Method
    public void displayEmployee() {
        // System.out.println("ID = " + this.id);
        System.out.println("Name = " + this.name);
        System.out.println("Salary = " + this.salary);
    }

    public String getName(){ // getName เป็นชื่อ medthod
        return this.name;
    }

    public Double getSalary(){
        return this.salary;
    }

    // public String getID(){
    //     return this.id;
    // }

    public void bonus() {
        System.out.println("Show bonus Employee");

    }

}