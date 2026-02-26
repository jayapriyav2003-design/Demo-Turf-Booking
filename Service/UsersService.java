package Service;

import Model.Users;

import java.util.ArrayList;
import java.util.Scanner;

public class UsersService
{
      static ArrayList <Users> UsersList = new ArrayList<>();
      Scanner scanner = new Scanner(System.in);


      UsersService()
      {
          UsersList.add(new Users(1, "jaya@123", "1234"));
          UsersList.add(new Users(2, "priya@123", "5678"));

      }


      static void Registration(Users users)
      {
          for (Users person : UsersList)
          {

              if (users.getEmail().equals(person.getEmail())) {
                  System.out.println("The User is Already Exit");
              }
              else {
                  UsersList.add(users);
                  System.out.println("The User is registered");

              }

          }
      }

          public void login(String email,String Password)

          {
              for (Users login : UsersList)
              {
                  if(login.getEmail().equals(email))
                  {
                      if(login.getPassword().equals(Password))
                      {
                          System.out.println("The User is Exist");
                      }
                      else
                      {
                          System.out.println("The Password is Wrong");
                      }
                  }
                  else
                  {
                      System.out.println("The email is not exist , PLese Register the email");
                  }
              }

          }




      }




