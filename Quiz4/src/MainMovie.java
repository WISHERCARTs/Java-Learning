public class MainMovie {
    public static void main(String[] args) {
        // สร้างหนัง 2 เรื่อง
        Movie movie1 = new Movie("Avengers", "2025-05-05");
        Movie movie2 = new Movie("Batman", "2025-05-06");

        // สร้าง object สำหรับจัดการการจอง
        CustomerBooking cb = new CustomerBooking();

        // จองที่นั่งสำหรับหนัง 2 เรื่อง
        cb.bookSeat(movie1, 12);      // จอง Avengers ที่นั่ง 12 → ได้
        cb.bookSeat(movie2, 12);      // จอง Batman ที่นั่ง 12 → ซ้ำ จะถูกปฏิเสธ
        cb.bookSeat(movie2, 15);      // จอง Batman ที่นั่ง 15 → ได้

        // เขียนรายการจองลงไฟล์ booking.txt
        cb.writeBookingsToFile("booking.txt");
    }
}
