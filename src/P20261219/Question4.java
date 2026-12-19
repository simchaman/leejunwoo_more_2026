package P20261219;

import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 첫번째 문자를 입력을 받아서 변수에 저장
        System.out.print("첫번째 숫자를 입력해주세요>");
        char a = scanner.nextLine().charAt(0);

        // 두번째 숫자를 입력을 받아서 변수에 저장
        System.out.print("두번째 숫자를 입력해주세요>");
        int b = scanner.nextInt();

        // char를 int로 형변환한다.
        // 형변환한 int에 입력받은 숫자를 더한다.a
        char sum = (char)(a + b);

        // 더한 숫자를 char로 출력한다.
        System.out.printf("당신이 입력한 문자는 %s과 %d이고 %s부터 %d번째 알파벳은 %s입니다.",a,b,a,b,sum);
    }
}
