public class CreatedState implements ApplicationState {

    @Override
    public void submit(Application application) {
        System.out.println("Application submitted.");
        application.setState(new SubmittedState());
    }

    @Override
    public void review(Application application) {
        throw new IllegalStateException(
                "Cannot review application before submission."
        );
    }

    @Override
    public String getStatus() {
        return "Created";
    }
}