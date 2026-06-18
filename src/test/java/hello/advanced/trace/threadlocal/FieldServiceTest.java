package hello.advanced.trace.threadlocal;

import hello.advanced.trace.threadlocal.code.FieldService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

@Slf4j
public class FieldServiceTest {

    private FieldService fieldService = new FieldService();

    @Test
    void field(){
        log.info("main start");

        /**
         * 원래 익명 클래스 방식으로 쓰면
         * Runnable userA = new Runnable() {
         *     @Override
         *     public void run() {
         *         fieldService.logic("userA");
         *     }
         * };
         * Runnable은 함수형 인터페이스(Functional Interface) 입니다
         * 람다식은 함수형 인터페이스의 구현체를 간단하게 표현하는 문법입니다.
         * 구조를 보면 (매개변수) -> { 실행할 코드 } 인데
         * Runnable.run()은 매개변수가 없고 반환값도 없기 때문에:
         * */

        Runnable userA = () -> {
            fieldService.logic("userA");
        };

        Runnable userB = () -> {
            fieldService.logic("userB");
        };

        Thread threadA = new Thread(userA);
        threadA.setName("thread-A");

        Thread threadB = new Thread(userB);
        threadB.setName("thread-B");

        threadA.start();
        sleep(2000); //동시성 문제 발생 x
        //sleep(100) : 동시성 문제 발생 o
        threadB.start();

        sleep(3000); //메인 쓰레드 종료 대기
        log.info("main exit");

    }

    private void sleep(int millis){
        try{
            Thread.sleep(millis);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

}
