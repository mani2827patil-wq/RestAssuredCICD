import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APITest {

    @Test
    public void sampleTest() {
        System.out.println("Sample Test Passed");
        System.out.println("CI Trigger");
    }

}
