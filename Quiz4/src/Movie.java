public class Movie {
    private String title; // ชื่อภาพยนตร์
    private String date;  // วันที่ฉาย

    // Constructor: ใช้สำหรับตั้งค่าชื่อและวันฉายตอนสร้าง object
    public Movie(String title, String date) {
        this.title = title;
        this.date = date;
    }

    // Getter และ Setter สำหรับ title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter และ Setter สำหรับ date
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // เมธอดเพื่อสร้าง key สำหรับใช้ใน Map (เช่น Avengers_2025-05-05)
    public String getKey() {
        return title + "_" + date;
    }
}
