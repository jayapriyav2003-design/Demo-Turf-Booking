package Model;

public class Turf
{
  private   int Id;
  private String turf;
  private String [] Slots ;
  private String[] status;
    private double price;

 public Turf(int Id,String turf,String [] Slots,String [] status,double price)
  {
      this.Id = Id;
      this.turf = turf;
      this.Slots = Slots;
      this.status = status;
      this.price = price;

  }


  public int getId()
  {
      return Id;

  }

  public String getTurf()
  {
      return turf;
  }

  public String[] getSlots()
  {
      return Slots;
  }


    public String[] getStatus()
    {
        return status;
    }

    public double getPrice()
    {
        return price;
    }




}
