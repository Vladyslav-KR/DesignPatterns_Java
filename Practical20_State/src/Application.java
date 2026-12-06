public class Application {

    private ApplicationState state;

    public Application() {
        this.state = new CreatedState();
    }

    public void submit() {
        state.submit(this);
    }

    public void review() {
        state.review(this);
    }

    public void setState(ApplicationState state) {
        this.state = state;
    }

    public String getStatus() {
        return state.getStatus();
    }
}