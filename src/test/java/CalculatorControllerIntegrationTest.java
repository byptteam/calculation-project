import org.example.Main;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = Main.class)
class CalculatorControllerIntegrationTest {

    @LocalServerPort
    private int port;


    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testAddEndpoint() {
        String url = "http://localhost:" + port + "/api/calculator/add?a=5&b=3";
        Double result = restTemplate.getForObject(url, Double.class);
        assertEquals(8.0, result, "Addition endpoint should return 8.0");
    }

    @Test
    void testSubtractEndpoint() {
        String url = "http://localhost:" + port + "/api/calculator/subtract?a=5&b=3";
        Double result = restTemplate.getForObject(url, Double.class);
        assertEquals(2.0, result, "Subtraction endpoint should return 2.0");
    }

    @Test
    void testMultiplyEndpoint() {
        String url = "http://localhost:" + port + "/api/calculator/multiply?a=5&b=3";
        Double result = restTemplate.getForObject(url, Double.class);
        assertEquals(15.0, result, "Multiplication endpoint should return 15.0");
    }
    @Test
    void testDivideEndpoint() {
        String url = "http://localhost:" + port + "/api/calculator/divide?a=6&b=3";
        Double result = restTemplate.getForObject(url, Double.class);
        assertEquals(2.0, result, "Division endpoint should return 2.0");
    }

}