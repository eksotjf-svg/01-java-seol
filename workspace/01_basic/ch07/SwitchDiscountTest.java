package ch07;

/*
    회원 등급에 따른 할인 혜택을 적용하는 예제
    A, 골드 등급: 50% 할인
    B, 실버 등급: 30% 할인
    C, 브론즈 등급: 10% 할인
    D, 일반 등급: 0% 할인
 */
public class SwitchDiscountTest {
    public static void main(String[] args) {
        int price = 10000; // 정상가
        char grade = 'C'; // 회원 등급
        int discountRate = 0; // 할인률
        int lastPrice = price; // 할인가

        // v02 - switch 문 사용
        switch (grade) {
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
        }


        // v01 - if 문 사용
        if(grade == 'A'){
            discountRate = 50;
        } else if(grade == 'B'){
            discountRate = 30;
        } else if(grade == 'C'){
            discountRate = 10;
        }

        lastPrice = (int) (price * (1-discountRate/100.0)); //discountRate int형 변수라 할인률 소수값 사용해야하므로 double이 되어야한다.
        //double형을 lastPrice 에 맞게 int형으로 명시적 형변환 추가로 진행해줘야 오류 발생하지 않는다.

        System.out.printf("회원님은 %s등급이므로 정상가 %d원에서 %d%% 할인된 가격 %d원 입니다. ", grade, price, discountRate, lastPrice);

    }
}
