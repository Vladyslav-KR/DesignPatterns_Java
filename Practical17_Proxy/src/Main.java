public class Main {

    public static void main(String[] args) {

        System.out.println("Scenario 1: Create image proxy");

        ImageLoader image1 = new ImageProxy("photo1.jpg");

        System.out.println("Proxy created.");
        System.out.println();


        System.out.println("Scenario 2: First display");

        image1.display();

        System.out.println();


        System.out.println("Scenario 3: Second display");

        image1.display();
    }
}