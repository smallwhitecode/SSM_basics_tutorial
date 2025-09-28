import com.atguigu.spring.controller.BookController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

/**
 * @Author:李强
 * @Date:2025/9/23
 * @Description:SSM
 */

@SpringJUnitConfig(locations = {"classpath:tx-annotation.xml"})
public class TxByAnnotationTest {

    @Autowired
    private BookController bookController;

    @Test
    public void testBuyBook() {
        //bookController.buyBook(1, 1);
        bookController.checkout(1, new Integer[]{1, 2});
    }
}
