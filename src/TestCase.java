import java.util.List;
public class TestCase {
    private String id;
    private String  title;
    private List<String> steps;
    private String expectedResult;
    private TestType type;

public TestCase(String id, String title , List<String> steps, String expectedResult, TestType type){
    this.id = id;
    this.title = title;
    this.steps = steps;
    this.expectedResult = expectedResult;
    this.type = type;
}
public String getId(){
    return id;
}
public String getTitle(){
    return title;
}
public List<String> getSteps(){
    return steps;
}
public String getExpectedResult(){
    return expectedResult;
}
public TestType getType(){
    return type;
}
}