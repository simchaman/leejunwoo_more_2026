package P20261219;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 정수 입력을 받아서 변수에 저장
        System.out.print("정수를 입력해주세요>");
        int a = scanner.nextInt();

        // 입력받은 정수를 16진수로 출력
        System.out.printf("16진수:%x",a);
    }
}
