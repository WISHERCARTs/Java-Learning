public class q22 {

    public static void main(String[] args) {
        // for loop
        // for(ค่าเริ่มต้นของตัวแปร;เงื่อนไข;เปลี่ยนแปลงค่าตัวแปร){
        //     คำสั่ฃเมื่อเงื่อนไขเป็นจริง;
        // }

        // for(int i = 1; i <=3 ;i++){
        //     System.out.println("outer"+i);
        //     for(int j=1; j < 5;j++){
        //         System.out.println("inner"+ j);
        //     }
        // }

        int i=1,j=1;
        while (i<=3) {
            System.out.println("inner = "+i);
            j = 1; // inner = 1
                    /*outer = 1
                    outer = 2
                    outer = 3
                    outer = 4
                    outer = 5
                    inner = 2
                    outer = 1
                    outer = 2
                    outer = 3
                    outer = 4
                    outer = 5
                    inner = 3
                    outer = 1
                    outer = 2
                    outer = 3
                    outer = 4
                    outer = 5*/
            while (j<=5) {
                System.out.println("outer = "+j);
                j++;
            }
            i++;
        }
    }
}