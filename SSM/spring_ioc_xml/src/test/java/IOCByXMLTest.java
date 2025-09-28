import com.atguigu.spring.pojo.Clazz;
import com.atguigu.spring.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author:李强
 * @Date:2025/9/21
 * @Description:SSM
 */

public class IOCByXMLTest {
    @Test
    public void testIOC() {
        // 获取IOC容器
        ApplicationContext ioc = new ClassPathXmlApplicationContext("spring-ioc.xml");
        // 获取IOC容器中的bean
        Student studentOne = (Student) ioc.getBean("studentOne");
        System.out.println(studentOne);
    }

    @Test
    public void testDI() {
        ApplicationContext ioc = new ClassPathXmlApplicationContext("spring-ioc.xml");
        // 获取Bean
        Student student = ioc.getBean("studentSix", Student.class);
        System.out.println(student);
        /* Clazz clazzInner = ioc.getBean("clazzInner", Clazz.class);
        System.out.println(clazzInner); */
        /* Clazz clazz = ioc.getBean("clazzOne", Clazz.class);
        System.out.println(clazz); */
    }
}
