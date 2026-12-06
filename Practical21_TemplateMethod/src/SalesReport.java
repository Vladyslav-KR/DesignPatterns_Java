
public class SalesReport extends ReportTemplate {

    @Override
    protected void loadData() {
        System.out.println("Loading sales data");
    }

    @Override
    protected void format() {
        System.out.println("Formatting sales report as table");
    }

    @Override
    protected void saveReport() {
        System.out.println("Saving sales report");
    }
}
