package th.tech;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyClass02 {
    public static void main(){
        int num1, num2, result;

        Scanner sc =new Scanner(System.in);
        try {
            System.out.println("ป้อนตัวเลขตัวที่ 1 : ");
            num1 = sc.nextInt();
            System.out.println("ป้อนตัวเลขตัวที่ 2 : ");
            num2 = sc.nextInt();
        }catch (InputMismatchException ex){
            System.out.println("กรุณาป้อนเเค่ตัวเลขเท่านั้น ห้ามป้อนตัวอักษรนะจ๊ะ ^-^");
            return;
        }

        System.out.println("+++++++++++++++++++++++++++++++");
        result = num1 / num2;
        System.out.println("ผลหารที่คำนวณได้คือ : " + result);
    }
}
