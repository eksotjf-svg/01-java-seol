package ch08;

// 2 ~ 9단 출력
// 2 X 1 = 2 3 X 1 = 3 4 X 1 = 4 ...
// 2 X 2 = 4 3 X 2 = 6 4 X 2 = 8 ...
// ...
// 2 X 9 = 18 3 X 9 = 27 4 X 9 = 36 ...
public class ForGugudanAllTest {
    public static void main(String[] args) {
        for(int i = 1; i <= 9; i++){
            for(int j = 2; j <= 9; j++){
                System.out.printf("%d X %d = %d\t", j, i, j*i); // \t 을 통해 정렬
            }
            System.out.println();
        }
    }
}
