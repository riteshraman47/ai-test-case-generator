import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        TestCase tc = new TestCase(
            "TC_001",
            "Valid login",
            List.of("Open login page", "Enter valid email and password", "Click Login"),
            "User sees the dashboard",
            TestType.POSITIVE
        );
        System.out.println(tc.getTitle());
        AIClient ai = new AIClient();
String answer = ai.send("Write 1 test case for a login page");
System.out.println(answer);
    }
}