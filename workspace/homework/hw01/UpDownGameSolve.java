package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int randNum = (int) (Math.random() * 50) + 1;
        int count = 1;


        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            int num = scanner.nextInt();

            if(num >= 1 && num <=50){
                if(num < randNum){ // UP
                    System.out.println("UP");
                    count++;
                } else if(num > randNum){ // DOWN
                    System.out.println("DOWN");
                    count++;
                } else { // 정답
                    System.out.println("정답입니다! " + count + "번 만에 맞혔습니다.");
                    break;
                }
            } else {
                System.out.println("1~50 사이 숫자를 입력해 주세요.");
            }
        }
        scanner.close();
    }
}
