package Service;

import Model.Turf;

import java.util.ArrayList;

public class TurfService
{

    ArrayList<Turf> Turfdetails = new ArrayList<>();


   public TurfService()
    {
        Turfdetails.add(new Turf(1,"Green Turf Football Ground",new String[]{"6.00 A.M - 7.00 A.M","7.00 A.M - 8.00 A.M","8.00 A.M - 9.00 A.M"},new String[]{"Available","Booked"},1500));
        Turfdetails.add(new Turf(2,"Fit Arena Cricket Net",new String[]{"6.00 A.M - 7.00 A.M","7.00 A.M - 8.00 A.M","8.00 A.M - 9.00 A.M"},new String[]{"Available","Booked"},2000));
        Turfdetails.add(new Turf(3,"PlayZone Badminton Court",new String[]{"6.00 A.M - 7.00 A.M","7.00 A.M - 8.00 A.M","8.00 A.M - 9.00 A.M"},new String[]{"Available","Booked"},2500));

    }

    public ArrayList<Turf> AllTurf()
    {
        return Turfdetails ;

    }


    public String[] getSlots(int id)
    {

        for (Turf turf : Turfdetails)
        {
            if(turf.getId()==(id))
            {
                return turf.getSlots();
            }
        }
        return null;

    }



    public void BookedStatus ( int id ,String slot)

    {
        for (Turf turf : Turfdetails)
        {
            if (turf.getId() == id)
            {
                String[] slots = turf.getSlots();
                String[] status = turf.getStatus();

                for (int i = 0; i < slots.length; i++)
                {
                    if (slots[i].equals(slot))
                    {
                        if (status[i].equals("Available"))
                        {
                            status[i] = "Booked";
                            System.out.println("Slot booked successfully ");
                        }
                        else
                        {
                            System.out.println("Slot already booked ");
                        }
                        return;
                    }
                }

                System.out.println("Slot not found");
                return;
            }
        }

        System.out.println("Turf not found ");
    }

    public double getTurfPrice (int id)
    {
        for(Turf turf : Turfdetails)
        {
            if(turf.getId()==id)
            {
                return turf.getPrice();
            }

        }
        return 0.0;

    }



}



