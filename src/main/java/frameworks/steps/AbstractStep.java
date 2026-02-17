package frameworks.steps;

public abstract class AbstractStep implements Step {

    protected Step next;

    @Override
    public void setNext(Step step) {
        this.next = step;
    }

    protected void executeNext() {
        if (next != null) {
            next.execute();
        }
    }
}
