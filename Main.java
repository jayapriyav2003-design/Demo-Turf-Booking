import DAO.PaymentDAO;
import DAO.UserDAO;
import DAO.SlotDAO;
import DBconnection.Dbconnection;
import Model.Payment;
import Service.PaymentService;
import Service.TurfService;
import Model.Turf;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException {

        Connection connection = Dbconnection.getConnection();
        System.out.println("Successfully connected");

        UserDAO dao = new UserDAO();
     //   boolean result = dao.login("priya@gmail.com", "1234");

        int userId = dao.login("priya@gmail.com", "1234");

        if (userId == -1) {
            System.out.println("Invalid Login");
            return;
        }

        System.out.println("Login Successful");

        Scanner scanner = new Scanner(System.in);




        // SLOT BOOKING
       /* SlotDAO slotDAO = new SlotDAO();
        System.out.println("Enter Slot ID:");
        int slotId = scanner.nextInt();

        if (slotDAO.isSlotAvailable(slotId))

        {
            slotDAO.bookSlot(slotId);
            System.out.println("Slot Booking Successful");
        }
        else
        {
            System.out.println("Slot Not Available");
        }


        */


        // TURF SERVICE
        TurfService service = new TurfService();
        ArrayList<Turf> turfs = service.AllTurf();

        System.out.println("Available Turfs:");
        for (Turf turf : turfs)
        {
            System.out.println(turf.getId() + " - " + turf.getTurf());
        }

        System.out.print("Enter Turf ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        String[] slots = service.getSlots(id);

        if (slots != null) {
            System.out.println("Available Slots:");
            for (String slot : slots) {
                System.out.println(slot);
            }

            System.out.print("Enter Slot to Book: ");
            String selectedSlot = scanner.nextLine();
            service.BookedStatus(id, selectedSlot);
        }

        double price = service.getTurfPrice(id);
        System.out.println("Amount for selected Turf: " + price);




//PAYMENT SELECTION



        PaymentDAO paymentDAO = new PaymentDAO();
        String paymentType = "";

        Payment payment = new Payment(paymentType);

        boolean saved = paymentDAO.savePayment(userId, price, payment, "SUCCESS");

        if(saved)
        {
            System.out.println("Payment stored in database");
        }






        // PAYMENT
        PaymentService paymentService = new PaymentService();

        System.out.println("Select Payment Method:");
        System.out.println("1 --- Cash");
        System.out.println("2 --- UPI");
        System.out.println("3 --- Card");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                paymentService.cash();
                break;
            case 2:
                paymentService.upi();
                break;
            case 3:
                paymentService.card();
                break;
            default:
                System.out.println("Invalid Payment Option");
        }

        scanner.close();
    }
}