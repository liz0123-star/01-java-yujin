package ch08;

// 1부터 5까지의 합계를 구하시오.
public class WhileTest {
    public static void main(String[] args) {
        int i = 1; // 시작 숫자
        int num = 5; // 마지막 숫자
        int sum = 0; // 합계

        // 반복문 없이 구현
        /*
        sum += i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++; // 2

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++; // 3

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++; // 4

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++; // 5

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++; // 6
         */

        // while로 구현
        while (i <= num) {
            sum += i;
            System.out.println("i: " + i + ", sum: " + sum);
            i++;
        }

        System.out.println(i + "부터 " + num + "까지의 합계: " + sum);
    }
}
