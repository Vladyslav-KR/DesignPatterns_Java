public class LegacyFileWriter {

    public void writeEntry(String tag, String payload) {
        System.out.println(
                "[" + tag + "] " + payload
        );
    }
}