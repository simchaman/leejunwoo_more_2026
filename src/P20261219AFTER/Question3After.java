package P20261219AFTER;

import java.util.Scanner;

public class Question3After {
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 첫번째 알파벳 입력을 받아서 변수에 저장
        System.out.print("첫번째 문자를 입력해주세요>");
        char a = scanner.nextLine().charAt(0);

        // 두번째 알파벳 입력을 받아서 변수에 저장
        System.out.print("두번째 문자를 입력해주세요>");
        char b = scanner.nextLine().charAt(0);

        // 첫번째 알파벳와 두번째 알파벳의 차이를 구한다
        // char는 뺄셈이 가능하니까 차이를 구하면 그 사이의 알파뱃의 개수가 나온다.
        System.out.print(b-a-1);
        System.out.println("개 입니다.");
    }
}
