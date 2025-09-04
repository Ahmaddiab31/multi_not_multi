import java.util.Scanner;
import java.math.*;

public class Main {
    public static double multiply(double a, double b){
        if( b ==0){
            return 0;
        }
        if (b < 0){
            return -multiply(a, -b);
        }
        return a+multiply(a,b - 1);

    }
    public static void main(String[] args) {
        System.out.println("Выбрите способ умножения");
        System.out.println("1-через сложение");
        System.out.println("2-через деления");
        System.out.println("3-через логарифмы");
        System.out.println("4-через multply");
        System.out.println("5-через рекурсию");
        Scanner scan =new Scanner(System.in);
        System.out.println("Введите номер сбособа:");
        int p= scan.nextInt();
        if(p>0&&p<5){
        System.out.println("Введите первое чесло");
        double a = scan.nextDouble();
        System.out.println("Введите второе чесло");
        double b = scan.nextDouble();
        if(p==1) {
            //1-
            double c = 0;
            for (int i = 0; b > i; i++) {
                c = c + a;
            }
            System.out.println(c);
        } else if (p==2) {



        //2-
        double c2 =a/(1/b);
        System.out.println(c2);}
        else if (p==3) {
        //3-
        double loga =Math.log(a);
        double logb =Math.log(b);
        double res =Math.exp(loga +logb);
        System.out.println(res);}
        else if (p==4) {
            //4-
            BigDecimal num1 = new BigDecimal(a);
            BigDecimal num2 = new BigDecimal(b);
            BigDecimal resu = num1.multiply(num2);
            System.out.println(resu);
        } else if (p==5) {
            //5-
            System.out.println(multiply(a, b));
        }}else {
            System.out.println("NOTHING!!!");
        }


    }
}
