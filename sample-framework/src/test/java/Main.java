import org.testng.TestNG;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestSuites(List.of("src/test/resources/testng.xml"));
        testng.run();

        if (testng.getStatus() != 0) {
            System.exit(testng.getStatus());
        }
    }
}
