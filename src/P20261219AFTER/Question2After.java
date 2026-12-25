package P20261219AFTER;

import java.util.Scanner;

public class Question2After {
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 첫번째 정수 입력을 받아서 변수에 저장
        System.out.print("첫번째 숫자를 입력해주세요>");
        byte a = scanner.nextByte();

        // 두번째 정수 입력을 받아서 변수에 저장
        System.out.print("두번째 숫자를 입력해주세요>");
        byte b = scanner.nextByte();

        // 첫번째 byte로 더하기 더하는 메소드를 호출
        System.out.println(plus(a,b));
        // byte를 oo 데이터 형으로 변환 더한 값을 출력
        System.out.println();

        // string으로 출력하기
        System.out.println(a + ""+b);


    }
    // 두 수를 더하는 메소드
    public static byte plus(byte a, byte b) {
        byte c = (byte)(a + b);
        return c;
    }
}
