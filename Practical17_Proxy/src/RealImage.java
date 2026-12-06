public class RealImage implements ImageLoader {

    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println(
                "Loading " + fileName +
                " from disk (expensive)"
        );
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}