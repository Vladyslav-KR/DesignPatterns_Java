
public abstract class ReportTemplate {

    // Template Method — загальний алгоритм
    public final void generateReport() {
        loadData();
        format();
        saveReport();
    }

    protected abstract void loadData();

    protected abstract void format();

    protected abstract void saveReport();
}
