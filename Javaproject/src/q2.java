public class q2 {
        public static void main(String[] args) {
            int rows = 5; // จำนวนแถวที่ต้องการพิมพ์
    
            for (int i = 1; i <= rows; i++) {
                // พิมพ์ช่องว่าง
                for (int j = 1; j <= rows - i; j++) {
                    System.out.print(" ");
                }
                // พิมพ์เครื่องหมายดอกจัน
                for (int k = 1; k <= (2 * i - 1); k++) {
                    System.out.print("*");
                }
                //for (int l = 1;) k
                // ขึ้นบรรทัดใหม่
                System.out.println();
            }
        }
    }
