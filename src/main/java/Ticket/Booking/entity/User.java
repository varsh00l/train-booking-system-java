package Ticket.Booking.entity;

import java.util.List;
import java.util.UUID;

public class User {
    private String UserName;
    private String UserId;
    private String password;
    private String hashedpw;
    private List<Ticket> ticketsBooked;

    public User() {
    }

    public User(String userName, String userId, String password, String hashedpw, List<Ticket> ticketsBooked) {
        this.UserName = userName;
        this.UserId = userId;
        this.password = password;
        this.hashedpw = hashedpw;
        this.ticketsBooked = ticketsBooked;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserId() {
        return UserId;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public void setUserId(String userId) {
        UserId = userId;
    }

    public List<Ticket> getTicketsBooked() {
        return ticketsBooked;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    public String getHashedpw() {
        return hashedpw;
    }

    public void setHashedpw(String hashedpw) {
        this.hashedpw = hashedpw;
    }
    public void printTickets(){
        for(int i=0;i<ticketsBooked.size();i++){
            System.out.println(ticketsBooked.get(i).getTicketInfo());
        }
    }
}
