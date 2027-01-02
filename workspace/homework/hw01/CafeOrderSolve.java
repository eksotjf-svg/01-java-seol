package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu = 1;
        int price = 0;
        int quantity = 0;
        int totalPrice = 0;

        do {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");

            // 1. 메뉴 번호 입력
            System.out.print("메뉴 번호 입력: ");
            menu = scanner.nextInt();
            switch (menu) {
                case 0 : continue;
                case 1 :
                    price = 3000;
                    break;
                case 2 :
                     price = 3500;
                     break;
                case 3 :
                     price = 4000;
                     break;
                default :
                     System.out.println("잘못된 메뉴 번호입니다.");
                     continue;
            }

            // 2. 수량 입력
            System.out.print("수량 입력: ");
            quantity = scanner.nextInt();
            if(quantity < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            } else {
                totalPrice += price * quantity;
            }

        } while (menu != 0);

        int discountPrice = (totalPrice >= 15000) ? totalPrice / 10 : 0;
        int finalPrice = totalPrice - discountPrice;

        System.out.println("총 주문 금액: " + totalPrice + "원");
        System.out.println("할인 금액: " + discountPrice + "원");
        System.out.println("최종 결제 금액: " + finalPrice + "원");

        scanner.close();
    }
}
