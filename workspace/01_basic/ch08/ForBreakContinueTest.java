package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {
        int sum = 0;
        for(int i = 1; i <= 100; i++){
            // 짝수일때 sum을 누적하지 않는다.
            if(i % 2 == 0){
                continue; // 남아있는 코드 실행하지 않고, 증감식 부분으로 넘어가 다음 반복(사이클) 진행
            }
            sum += i;
        }
        System.out.println("1~100 홀수 합계: " + sum);

        // 1~100 합계
        sum = 0;
        int num = 1;
        while(true){
            sum += num;
            num++;
            if(num > 100){
                break; // while문 중단
            }
        }
        System.out.println("1~100 합계: " + sum);
    }
}
