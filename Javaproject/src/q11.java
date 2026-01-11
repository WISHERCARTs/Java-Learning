import java.util.Scanner;
public class q11 {
    public static void main(String[] args) {
        // ดัขนีมวลกาย BMI 
        Scanner sc = new Scanner(System.in);
        System.out.println("kg");
        Double weight = sc.nextDouble();
        System.out.println("height");
        Double height = sc.nextDouble();
        height /= 100; // height=hight/100

        Double bmi = weight/(height*height);
         
        System.out.println(weight);
        System.out.println(height);
        System.out.println(bmi);
    }
}