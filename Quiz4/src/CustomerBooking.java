import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CustomerBooking {
    // Map สำหรับเก็บการจอง: key = "ชื่อหนัง_วัน", value = หมายเลขที่นั่ง
    private Map<String, Integer> bookings = new HashMap<>();

    // เมธอดสำหรับจองที่นั่ง
    public boolean bookSeat(Movie movie, int seatNumber) {
        // ตรวจสอบว่ามีคนจองที่นั่งนี้แล้วหรือยัง (ดูจาก value ซ้ำหรือไม่)
        if (bookings.containsValue(seatNumber)) {
            System.out.println("ที่นั่งนี้มีคนจองแล้ว");
            return false;
        } else {
            // ถ้าไม่ซ้ำ ให้จองที่นั่ง
            bookings.put(movie.getKey(), seatNumber);
            System.out.println("คุณจองตั๋วได้");
            return true;
        }
    }

    // เมธอดสำหรับเขียนข้อมูลการจองทั้งหมดลงไฟล์
    public void writeBookingsToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // วนลูปผ่าน Map แล้วเขียนข้อมูลแต่ละรายการลงไฟล์
            for (Map.Entry<String, Integer> entry : bookings.entrySet()) {
                writer.write("เรื่อง: " + entry.getKey() + ", ที่นั่ง: " + entry.getValue());
                writer.newLine(); // ขึ้นบรรทัดใหม่
            }
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการเขียนไฟล์: " + e.getMessage());
        }
    }
}
