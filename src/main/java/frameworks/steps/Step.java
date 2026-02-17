package frameworks.steps;

public interface Step {
    void setNext(Step step);
    void execute();
}
