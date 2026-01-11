public class q6 {
    // ***** การ check ชนิดข้อมูล ******
    public static void main(String[] agrs) {
        Integer a=10;
        Double b;
        String c = "Hello World";
        boolean d;
        Character e;
        Float f;
        
        // เป็น(True) / ไม่เป็น(False)
        boolean result = c instanceof String; //instanceof เอาไว้checkค่าว่าเป็น String ไหม (ตัวข้างหน้า instanceof ต้องเป็นชื่อ class เท่านั้น)
        System.out.println(result);

    }
}
