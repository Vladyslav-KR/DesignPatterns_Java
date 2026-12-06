public interface ApplicationState {

    void submit(Application application);

    void review(Application application);

    String getStatus();
}