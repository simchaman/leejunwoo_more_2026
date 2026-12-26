package P20261226;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {

        // 스캐너 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 브런치명을 입력받기
        System.out.print("브런치명을 선택하세요");
        String branch = scanner.nextLine();

        // 반복문 생성
        while (true)
        {
            // 커밋 모드를 물어보기
            System.out.println("커밋모드를 선택하세요 1:add 2:commit 3:push 4:create pull request 5:exit");
            // 원하는 커밋 모드를 입력받는다.
            int select = scanner.nextInt();

            // 각 상태를 저장하기 위한 불린
            boolean bAdd = false;
            boolean bCommit = false;
            boolean bPush = false;
            boolean bCreatPullRequest = false;

            // 입력 받은 커밋 모드로 어느 분기를 진행할지 선택한다.
            switch (select)
            {
                // add 일때
                case 1:
                    // add 할 시재를 입력받는다.
                    String sizai = scanner.nextLine();
                    System.out.printf("git add %d", sizai);

                    // add가 성공했다면 불린을 트루로 변경
                    bAdd = true;
                    break;
                // commit 일 때
                case 2:
                    // 앞에 add불린 값이 폴스인지 판별한다.
                    // 판별하는 이프문 안에 폴스가 맞으면 add를 해주세요를 출력 후, continue

                    // 위에 조건문을 통과했따면 commit 메세지를 입력받는다.

                    // 입력받은 커밋메세지를 더해서 메세지를 출력한다.
                    break;
                // push 일 때
                case 3:
                    // 앞에 add불린 값이 폴스인지 판별한다
                    // 판별하는 이프문 안에 폴스가 맞으면 add를 해주세요를 출력 후, continue
                    // 앞에 commit불린 값이 폴스인지 판별한다
                    // 판별하는 이프문 안에 폴스가 맞으면 commit를 해주세요를 출력 후, continue

                    // 위의 조건문을 통과했따면 푸쉬한다는 메세지를 출력한다.


                    break;
                // creat pull request 일 때
                case 4:
                    // 앞에 add불린 값이 폴스인지 판별한다
                    // 판별하는 이프문 안에 폴스가 맞으면 add를 해주세요를 출력 후, continue
                    // 앞에 commit불린 값이 폴스인지 판별한다
                    // 판별하는 이프문 안에 폴스가 맞으면 commit를 해주세요를 출력 후, continue
                    // 앞에 push불린 값이 폴스인지 판별한다
                    // 판별하는 이프문 안에 폴스가 맞으면 push를 해주세요를 출력 후, continue

                    // 위의 조건문을 통과했따면 푸쉬한다는 메세지를 출력한다.

                    break;
                // exit 일 떄
                case 5:
                    // 프로그램 종료 안내문
                    System.out.println("프로그램을 종료합니다.");
                    break;
                default:
            }
        }
    }
}
