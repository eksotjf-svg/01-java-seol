package ch08;

// 첫달에 1원을 받고 매달 두배씩 받을 때
// 3년째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1; // 월급 -> int형이 담을 수 없는 값(salary = 0 오류)이므로, long 사용

        for(int month = 1; month < 36; month++){
            // 36개월이면 2^(n-1)만큼 곱해줘야하기 때문에 36개월치면 n-1 인 35번 곱해줘야한다.
            System.out.println(month + "개월차 급여: " + salary);  // 월급 첫달이 1이므로,출력 먼저 해줘야한다.
            salary *= 2;
        }

        System.out.println("3년째의 급여: " + salary);

    }
}
