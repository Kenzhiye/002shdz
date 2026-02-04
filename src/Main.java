import srp.*;
import ocp.*;
import isp.*;
import dip.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("SRP");
        Order order = new Order("Laptop", 2, 1000);

        PriceCalculator calculator = new PriceCalculator();
        double totalPrice = calculator.calculateTotal(order);
        System.out.println("Total price: " + totalPrice);

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("VISA");

        srp.NotificationService srpNotification =
                new srp.NotificationService();
        srpNotification.sendConfirmationEmail("user@mail.com");

        System.out.println("\nOCP");
        Employee permanentEmployee = new Employee(
                "Alice",
                1000,
                new PermanentEmployeeSalary()
        );

        Employee internEmployee = new Employee(
                "Bob",
                1000,
                new InternEmployeeSalary()
        );

        System.out.println("Permanent salary: " +
                permanentEmployee.calculateSalary());

        System.out.println("Intern salary: " +
                internEmployee.calculateSalary());

        System.out.println("\nISP");
        Printer basicPrinter = new BasicPrinter();
        basicPrinter.print("Hello World");

        AllInOnePrinter allInOnePrinter =
                new AllInOnePrinter();
        allInOnePrinter.print("Document");
        allInOnePrinter.scan("Document");
        allInOnePrinter.fax("Document");

        System.out.println("\nDIP");
        MessageSender emailSender = new EmailSender();
        dip.NotificationService dipNotification =
                new dip.NotificationService(emailSender);
        dipNotification.sendNotification("Hello via Email");

        MessageSender smsSender = new SmsSender();
        dip.NotificationService dipNotification2 =
                new dip.NotificationService(smsSender);
        dipNotification2.sendNotification("Hello via SMS");
    }
}
