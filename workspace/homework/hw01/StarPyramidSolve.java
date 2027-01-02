package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int floor = 1;

        // 1. 피라미드 층수 입력
        do {
            System.out.print("피라미드 층수 입력 (1~10): ");
            floor = scanner.nextInt();

            if(floor < 1 || floor > 10){
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }

        } while(floor < 1 || floor > 10);

        // 2. 피라미드 별 찍기
        for(int i = 1; i <= floor; i++){
            // 스페이스 출력
            for(int j = 1; j <= floor-i; j++){
                System.out.print(" ");
            }
            // 별 출력
            for(int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            // 줄바꿈
            System.out.println();
        }

        scanner.close();
    }
}
