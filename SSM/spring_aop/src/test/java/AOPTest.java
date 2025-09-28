import com.atguigu.spring.proxy.annotation.Calculator;
import com.atguigu.spring.proxy.annotation.LoggerAspect;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author:李强
 * @Date:2025/9/23
 * @Description:SSM
 */

public class AOPTest {

    @Test
    public void testAOPByAnnotation() {
        ApplicationContext ioc = new ClassPathXmlApplicationContext("spring-annotation.xml");
        Calculator calculator = ioc.getBean(Calculator.class);
        calculator.div(10, 1);
    }
}
