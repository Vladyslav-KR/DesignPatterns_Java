public class LegacyLoggerAdapter implements Logger {

    private final LegacyFileWriter legacyWriter;
    private final String tag;

    public LegacyLoggerAdapter(
            LegacyFileWriter legacyWriter,
            String tag) {

        this.legacyWriter = legacyWriter;
        this.tag = tag;
    }

    @Override
    public void log(String message) {
        legacyWriter.writeEntry(tag, message);
    }
}