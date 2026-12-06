public class ReviewedState implements ApplicationState {

    @Override
    public void submit(Application application) {
        throw new IllegalStateException(
                "Cannot submit an already reviewed application."
        );
    }

    @Override
    public void review(Application application) {
        throw new IllegalStateException(
                "Application has already been reviewed."
        );
    }

    @Override
    public String getStatus() {
        return "Reviewed";
    }
}