
public class Main {

    public static void main(String[] args) {

        // Сценарій 1: звіт про продажі
        System.out.println("Scenario 1: Sales report");

        ReportTemplate salesReport = new SalesReport();
        salesReport.generateReport();


        // Сценарій 2: звіт про склад
        System.out.println("\nScenario 2: Inventory report");

        ReportTemplate inventoryReport = new InventoryReport();
        inventoryReport.generateReport();


        // Сценарій 3: послідовне формування обох звітів
        System.out.println("\nScenario 3: Generate both reports");

        salesReport.generateReport();
        inventoryReport.generateReport();
    }
}
