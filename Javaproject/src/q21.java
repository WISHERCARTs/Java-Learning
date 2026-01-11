public class q21 {
    public static void main(String[] args) {
        // while loop ใช้กับ จำนวนรอบท่ไม่ชัดเจน
        int count =1;
        while (true) { //variable เป็น true ได้ //count<=10
            System.out.println("Round = "+count+ " Hello World ");
            count++; // 2,3,4,5
            if(count==100) break;

        }
    }
}
