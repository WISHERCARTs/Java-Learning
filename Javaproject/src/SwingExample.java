import javax.swing.*;

public class SwingExample {
    public static void main(String[] args) {
        // สร้างหน้าต่าง JFrame
        JFrame frame = new JFrame("Hello Swing");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // สร้างป้ายข้อความ JLabel
        JLabel label = new JLabel("Welcome to Java Swing!", SwingConstants.CENTER);
        
        // เพิ่มป้ายลงในเฟรม
        frame.add(label);
        
        // แสดงหน้าต่าง
        frame.setVisible(true);
    }
}
