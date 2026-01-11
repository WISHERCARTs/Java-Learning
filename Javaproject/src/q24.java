/*1. พื้นฐานการเขียนโปรแกรมเชิงวัตถุ (Object-Oriented Concepts) (10 คะแนน)
สร้างคลาส Circle ที่มีตัวแปร radius (รัศมี) และฟังก์ชันดังนี้:

Constructor สำหรับกำหนดรัศมี
ฟังก์ชัน calculateArea สำหรับคำนวณพื้นที่วงกลม
ฟังก์ชัน calculateCircumference สำหรับคำนวณเส้นรอบวง
ให้เขียนโปรแกรมสร้าง object ของคลาสนี้ และแสดงพื้นที่และเส้นรอบวงเมื่อรัศมีเท่ากับ 7 */


// สร้างคลาส Circle
class Circle {
    private double radius;

    // Constructor สำหรับกำหนดรัศมี
    public Circle(double radius) {
        this.radius = radius;
    }

    // ฟังก์ชันสำหรับคำนวณพื้นที่
    public double calculateArea() {
        return Math.PI * radius * radius; // ใช้ Math.PI แทนค่า Pi เพื่อความแม่นยำ
    }

    // ฟังก์ชันสำหรับคำนวณเส้นรอบวง
    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }
}

public class q24 {
    public static void main(String[] args) {
        // สร้าง Object ของคลาส Circle โดยกำหนดรัศมีเป็น 7
        Circle myCircle = new Circle(7);

        // แสดงผลพื้นที่และเส้นรอบวง
        System.out.println("พื้นที่ของวงกลม: " + myCircle.calculateArea());
        System.out.println("เส้นรอบวงของวงกลม: " + myCircle.calculateCircumference());
    }
}
