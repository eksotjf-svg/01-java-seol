package ch09;

// 국어, 영어, 수학 점수를 이용해서 총점과 평균을 계산하시오.
public class ScoreTest {
    public static void main(String[] args) {
        int haruKor = 100; // 국어
        int haruEng = 90; // 영어
        int haruMath = 85; // 수학

        int namuKor = 90; // 국어
        int namuEng = 80; // 영어
        int namuMath = 75; // 수학

        // 각 학생의 총점과 평균 출력
        int haruSum = haruKor + haruEng + haruMath; // 총점
        double haruAvg = haruSum / 3.0; // 평균
//      haruAvg = Math.round(haruAvg); // 평균(소수 첫째자리 반올림)
        haruAvg = Math.round(haruAvg * 10) / 10.0; // 평균(소수 둘째자리 반올림) , 10곱하고 첫째자리에서 반올림 후 10나누기
        //셋째자리 반올림은 *100 / 100 넷째자리는 * 1000 / 1000
        System.out.println("하루의 총점: " + haruSum);
        System.out.println("하루의 평균: " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath; // 총점
        double namuAvg = namuSum / 3.0; // 평균
//      namuAvg = Math.round(namuAvg); // 평균(소수 첫째자리 반올림)
        namuAvg = Math.round(namuAvg * 10) / 10.0; // 평균(소수 둘째자리 반올림) , 10곱하고 첫째자리에서 반올림 후 10나누기 Math.round()는 long형
        System.out.println("나무의 총점: " + namuSum);
        System.out.println("나무의 평균: " + namuAvg);


        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0); // 소수의 정밀도 오차가 커질 수 있기 때문에 기존 double Avg 를 사용하지 않고, Sum으로 계산
        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);

    }
}
