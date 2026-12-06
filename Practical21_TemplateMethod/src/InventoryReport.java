
public class InventoryReport extends ReportTemplate {

    @Override
    protected void loadData() {
        System.out.println("Loading inventory data");
    }

    @Override
    protected void format() {
        System.out.println("Formatting inventory report as table");
    }

    @Override
    protected void saveReport() {
        System.out.println("Saving inventory report");
    }
}
