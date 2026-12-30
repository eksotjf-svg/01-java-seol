package ch08;

public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {
        for(int i = 10; i > 0; i--){
            System.out.println("카운트 다운: " + i);
            Thread.sleep(1000); //[카운트다운 기능] 쓰레드 사용은 추후 학습 예정(현재 미리 알 필요는 없음)
        }
        System.out.println("2027년이 밝았습니다! 새해복 많이 받으세요.");
    }
}
