package Service;

import Model.Payment;

public class PaymentService

{



    public void  cash()
    {

        Payment payment = new Payment("Cash");

        System.out.println("Cash Payment Successfully Credited");
        System.out.println("Your Turf is Booked");

    }




    public  void upi()

    {

        Payment payment = new Payment("UPI");

        System.out.println("UPI Payment Successfully Credited");
        System.out.println("Your Turf is Booked");

    }

    public void card()
    {

        Payment payment = new Payment("Card");

        System.out.println("Card Payment Successfully Credited");
        System.out.println("Your Turf is Booked");

    }
}
