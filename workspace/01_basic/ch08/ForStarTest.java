package ch08;

//  별 찍기
public class ForStarTest {
    public static void main(String[] args) {

        System.out.println("<star1>");
        star1(); // star1 메서드 호출
        System.out.println("\n<star2>");
        star2(); // star2 메서드 호출 - 하드 코딩: 유연성이 떨어진다.
        System.out.println("\n<star3>");
        star3(); // star3 메서드 호출 - 중첩 반복문 리펙토링: 간결하고, 수정에 용이하다
        System.out.println("\n<star4>");
        star4(); // star4 메서드 호출
        System.out.println("\n<star5>");
        star5(); // star5 메서드 호출

    }

//        *****
//        *****
//        *****
//        *****
//        *****
    static void star1(){
        for(int i = 0; i < 5; i++){
            for(int j = 0; j< 5; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

//        *
//        **
//        ***
//        *****
//        ****
    static void star2(){
        //하드 코딩 -> 유연성이 떨어진다.
        for(int i = 0; i < 1; i++){
            System.out.print("*");
        }
        System.out.println();
        for(int i = 0; i < 2; i++){
            System.out.print("*");
        }
        System.out.println();
        for(int i = 0; i < 3; i++){
            System.out.print("*");
        }
        System.out.println();
        for(int i = 0; i < 4; i++){
            System.out.print("*");
        }
        System.out.println();
        for(int i = 0; i < 5; i++){
            System.out.print("*");
        }
        System.out.println();
    }

//        *
//        **
//        ***
//        *****
//        ****
    static void star3(){
        for(int i = 0; i < 5; i++){ // i: 0,1,2,3,4
            for(int j = 0; j < i+1; j++){// j: 1,2,3,4,5
                //내부 코딩 동적(변수 i를 통해)으로 실행
                System.out.print("*");
            }
            System.out.println();
        }
    }

//        *****
//        ****
//        ***
//        **
//        *
    static void star4(){
        for(int i = 0; i < 5; i++){ // i: 0,1,2,3,4
            for(int j = 0; j < 5-i; j++){ // j: 5,4,3,2,1
                //내부 코딩 동적(변수 i를 통해)으로 실행
                System.out.print("*");
            }
            System.out.println();
        }
    }

//             *
//            **
//           ***
//          ****
//         *****
    static void star5(){
        for(int i = 0; i < 5; i++){ // i: 0,1,2,3,4
            for(int j = 0; j < 4-i; j++){ // 스페이스 j: 4,3,2,1,0
                //내부 코딩 동적(변수 i를 통해)으로 실행
                System.out.print(" ");
            }
            for(int j = 0; j < i+1; j++){ // * j: 1,2,3,4,5
                //내부 코딩 동적(변수 i를 통해)으로 실행
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
