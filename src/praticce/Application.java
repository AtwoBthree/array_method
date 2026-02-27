package praticce;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 숫자를 입력하세요 : " );
        int a = sc.nextInt();
        System.out.print("두 번째 숫자를 입력하세요 : " );
        int b = sc.nextInt();
        System.out.println("1. +  2. -  3. *  4. /");
        int c = sc.nextInt();

        Calculator cal = new Calculator();
        double answer;


        switch (c) {
            case 1:
                answer = cal.plus(a, b);
                System.out.println(answer);
                break;
            case 2:
                answer = cal.minus(a, b);
                System.out.println(answer);
                break;
            case 3:
                answer = cal.times(a, b);
                System.out.println(answer);
                break;
            case 4:
                answer = cal.division(a, b);
                System.out.println(answer);
                break;
        }

        int[] arrayA = {10, 34, 25, 32, 17};
        double sum = cal.sum(arrayA);
        double avg = cal.avg(sum, arrayA);
        System.out.println(sum);
        System.out.println(avg);

        double max = cal.maxcal(arrayA);
        System.out.println(max);






    }
}
