package P20261219AFTER;

import java.math.BigDecimal;
import java.util.Scanner;

public class Question5After
{
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 정수부분의 숫자를 입력받는다.
        System.out.print("정수부분의 숫자를 입력해주세요>");
        int integerPart1 = scanner.nextInt();
        // 소수 부분의 숫자를 입력받는다.
        System.out.print("소수부분의 숫자를 입력해주세요>");
        int fractionalPart1 = scanner.nextInt();
        // 입력받은 숫자 출력하기
        System.out.printf("첫번째로 입력 받은 소수는 %d.%d입니다.%n",integerPart1,fractionalPart1);
        // 입력받은 숫자 실제로 소수에 넣기
        // 소수점 자릿수 계산
        int num = fractionalPart1;
        int digits = 0;

        do {
            num /= 10;
            digits++;
        } while (num != 0);

        // 자릿수에 따라 소수점 나눌 값 정하기
        double divisor = Math.pow(10, digits);

        // 최종 값 넣기
        double result1 = integerPart1 + fractionalPart1 / divisor;
        // 실제 double로 바꾼 값
        System.out.println("첫번째 입력받은 값 : " + result1);



        // 정수부분의 숫자를 입력받는다.
        System.out.print("정수부분의 숫자를 입력해주세요>");
        int integerPart2 = scanner.nextInt();
        // 소수 부분의 숫자를 입력받는다.
        System.out.print("소수부분의 숫자를 입력해주세요>");
        int fractionalPart2 = scanner.nextInt();
        System.out.printf("두번째로 입력 받은 소수는 %d.%d입니다.%n",integerPart2,fractionalPart2);
        // 실제 double로 바꾸기
        double result2 = Double.parseDouble(integerPart2 + "." + fractionalPart2);
        // 실제 double로 바꾼 값
        System.out.println("두번째 입력받은 값 : " + result2);


        // 두 값을 더하기
        System.out.print("실제 double로 형변환한 값을 더하면 ");
        System.out.println(result1 + result2);

        // bigDecimal 로 변환해서 계산하기
        BigDecimal bgResuilt1 = new BigDecimal(integerPart1 + "." + fractionalPart1);
        BigDecimal bgResuilt2 = new BigDecimal(integerPart2 + "." + fractionalPart2);
        System.out.print("부동 소수점을 고려한 두 소수의 합은 ");
        System.out.println(bgResuilt1.add(bgResuilt2));
    }
}
