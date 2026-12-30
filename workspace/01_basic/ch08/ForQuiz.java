package ch08;

public class ForQuiz {
    public static void main(String[] args) {

        // 1~100 합계
        int sum = 0;
        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        System.out.println("1~100 합계: " + sum);

        // 1~100 홀수 합계
        //v01
        sum = 0;
        for(int i = 1; i <= 100; i+= 2){
            sum += i;
        }
        System.out.println("1~100 홀수 합계: " + sum);

        //v02
        sum = 0;
        for (int i = 1; i <= 100; i++){
            if(i % 2 != 0){
                sum += i;
            }
        }
        System.out.println("1~100 홀수 합계: " + sum);

        // 1~100 짝수 합계
        // v01
        sum = 0;
        for(int i = 2; i <= 100; i+=2){
            sum += i;
        }
        System.out.println("1~100 짝수 합계: " + sum);

        // v02
        sum = 0;
        for (int i = 1; i <= 100; i++){
            if(i % 2 == 0){
                sum += i;
            }
        }
        System.out.println("1~100 짝수 합계: " + sum);
    }
}
