public class SubmittedState implements ApplicationState {

    @Override
    public void submit(Application application) {
        throw new IllegalStateException(
                "Application has already been submitted."
        );
    }

    @Override
    public void review(Application application) {
        System.out.println("Application reviewed.");
        application.setState(new ReviewedState());
    }

    @Override
    public String getStatus() {
        return "Submitted";
    }
}