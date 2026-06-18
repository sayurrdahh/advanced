package hello.advanced;

import hello.advanced.trace.logtrace.FieldLogTrace;
import hello.advanced.trace.logtrace.LogTrace;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @configuration
 * -bean을 등록할 때 싱글톤이 되도록 보장해준다
 * 스프링은 @Configuration 어노테이션이 선언되어있는 클래스에서 @Bean을 찾아서 빈으로 등록합니다.
 * 일반적으로 객체를 생성할 때는 new 객체명()과 같이 객체를 생성하게 됩니다.
 * 객체를 필요로 하는 곳에서 매번 생성하게 되면 관리가 번거롭고, 같은 내용을 가진 객체를 중복으로 생성하게 될 수도 있습니다.
 * 스프링에 의해 빈으로 관리하게되면 빈으로 등록된 객체가 필요한 곳에서 자유롭게 가져다가 쓸 수 있게 됩니다.
 * */

@Configuration
public class LogTraceConfig {

    @Bean
    public LogTrace logTrace(){
        return new FieldLogTrace();
    }
}
