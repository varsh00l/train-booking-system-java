package Ticket.Booking;

import Ticket.Booking.Service.TrainService;
import Ticket.Booking.Service.UserService;
import Ticket.Booking.entity.Ticket;
import Ticket.Booking.entity.User;
import Ticket.Booking.util.userServiceUtil;

import java.io.IOException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        System.out.println("Running the train Booking System");
        Scanner scanner=new Scanner(System.in);
        int option=0;
        UserService userService;
        TrainService trainService;
        try{
            userService=new UserService();
        } catch (IOException e) {
            System.out.println("Something went wrong");
            return;
        }
        try{
            trainService=new TrainService();
        } catch (IOException e) {
            System.out.println("Something went wrong");
            return;
        }
        while(option!=7){
            System.out.println("Choose Options");
            System.out.println("1.Sign Up");
            System.out.println("2.Login");
            System.out.println("3.Fetch Bookings");
            System.out.println("4.Search a Train");
            System.out.println("5.Book a Seat");
            System.out.println("6.Cancel my Booking");
            System.out.println("7.Exit the App");
            option=scanner.nextInt();
            switch (option){
                case 1:
                    System.out.println("Enter the username to signup");
                    String NameToSignUp=scanner.next();
                    System.out.println("Enter the password to signUp");
                    String passwordTosignUp=scanner.next();
                    User userTosignUp=new User(NameToSignUp,UUID.randomUUID().toString() ,passwordTosignUp, userServiceUtil.hashPassword(passwordTosignUp),
                            new ArrayList<Ticket>());
                    userService.Signup(userTosignUp);
                    break;
                case 2:
                    System.out.println("Enter the UserName to Login");
                    String NameToLogin=scanner.next();
                    System.out.println("Enter the Password to Login");
                    String passwordToLogin= scanner.next();
                    User userToLogin=new User(NameToLogin,UUID.randomUUID().toString(),
                            passwordToLogin,userServiceUtil.hashPassword(passwordToLogin),new ArrayList<>());
                    try{
                        userService=new UserService(userToLogin);
                    } catch (IOException e) {
                        return;
                    }
                    break;
                case 3:
                    System.out.println("Fetching Your Bookings");
                    userService.fetchBooking();
                    break;
                case 4:
                    System.out.println("Enter the source");
                    String source= scanner.next();
                    System.out.println("Enter the Destination");
                    String destination= scanner.next();
                    trainService.searchTrains(source,destination);
                    break;
                case 5:
                    //to book a seat

            }










        }




    }
}  