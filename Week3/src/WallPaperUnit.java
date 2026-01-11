public class WallPaperUnit {

    //Artibute ที่ใช้เก็บข้อมูลหรือสถานะของออบเจกต์ 
    private String name;
    private double length;

    //constructor  สร้างและกำหนดค่าเริ่มต้นให้กับออบเจกต์ ของคลาสนั้นๆ
    public WallPaperUnit(String name, double length){
        this.name = name;
        this.length = length;
    }

    //Getters ดึงค่าของ Attributes ---> get.(???) || name เมธอด Getter จะมีชื่อว่า getName()
    public String getName(){ //getter คือการดึงข้อมูลออกไป
        return name; //มีแค่การ return ค่าออกไป
    }
    public double getLength(){
        return length;
    }

    //Setters ตั้งค่า (หรือเปลี่ยนค่า) ของ Attributes (ตัวแปรภายในคลาส) จากภายนอกคลาส || name เมธอด Setter จะมีชื่อว่า setName
    public void setName(String names){ //set คือ การ set ค่าลงไปในข้อมูล
        this.name = names ; // ใช้ this เพื่ออ้างถึง Attribute
        //name = names;
    }

    public void setLength(double length){
        this.length = length;
    }

    //ะสรFาง object จาก class ดังกลSาวอยSางนFอย 1 object จากนั้นใหFเรียก 2 methods และแสดงผลลัพธ\ออกมา (ถFามี)
    public static void main(String[] args) {

        //WallPaperUnit a = new WallPaperUnit("Wish", 50); //แบบคน ขก.
        WallPaperUnit a = new WallPaperUnit("Wish", 50); // Create an object
        // a.setName("Wish");
        // a.setLength(50);

        

        System.out.println("Name: " + a.getName());
        System.out.println("Length: " + a.getLength() + " meters");
    }
}
