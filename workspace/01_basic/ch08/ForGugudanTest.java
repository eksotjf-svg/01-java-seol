package ch08;

import java.util.Scanner;

public class ForGugudanTest {
    public static void main(String[] args) {
       // Scanner scanner = new Scanner(System.in);
        int dan = Integer.parseInt(args[0]); // 상위 Run/Debug Configurations 아래 화살표 클릭 > Edit Configuration  > 빈 칸에 3 입력한 값 받아 옴
        // String이 기본값이므로, Int로 변환

        for(int i = 1; i <= 9; i++){
            System.out.printf("%d X %d = %d\n", dan, i, dan*i);
        }
    }
}
