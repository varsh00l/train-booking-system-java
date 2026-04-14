package Ticket.Booking.entity;

import java.util.Date;

public class Ticket {
    private String ticketId;
    private String userId;
    private  String Source;
   private String destination;
   private Date dateOfTravels;
   private Train train;

    public Ticket() {
    }
    public String getTicketInfo(){
        return String.format("Ticket ID:%s belongs to User %s from %s to %s on %s",ticketId,userId,Source,destination,dateOfTravels);
    }
    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSource() {
        return Source;
    }

    public void setSource(String source) {
        Source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getDateOfTravels() {
        return dateOfTravels;
    }

    public void setDateOfTravels(Date dateOfTravels) {
        this.dateOfTravels = dateOfTravels;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public Ticket(String ticketId, String userId, String source, String destination, Date dateOfTravels, Train train) {
        this.ticketId = ticketId;
        this.userId = userId;
        Source = source;
        this.destination = destination;
        this.dateOfTravels = dateOfTravels;
        this.train = train;
    }
}
