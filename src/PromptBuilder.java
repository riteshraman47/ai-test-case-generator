public class PromptBuilder {

    public String build(String requirement, int count) {
        return """
            You are a QA engineer. Write exactly %d test cases for this requirement:
            %s

            Rules:
            - One test case per line. No other text.
            - Format: TYPE|TITLE|STEP1;STEP2;STEP3|EXPECTED
            - TYPE must be POSITIVE, NEGATIVE or EDGE.
            """.formatted(count, requirement);
    }
}