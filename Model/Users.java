package Model;

public class Users
{
    private int Id;
    private String email ;
    private String Password;

  public  Users(int Id,String email,String Password)
    {
        this.email = email;
        this.Password = Password;
        this.Id = Id;
    }


    public  int getId()
    {
        return Id;
    }

    public String getEmail()
    {
        return email;
    }

    public String getPassword()
    {
        return Password;
    }

}
