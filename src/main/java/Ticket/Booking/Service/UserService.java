package Ticket.Booking.Service;

import Ticket.Booking.entity.Ticket;
import Ticket.Booking.entity.Train;
import Ticket.Booking.entity.User;
import Ticket.Booking.util.userServiceUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private User user;
    private List<User> userList;
    private ObjectMapper objmap=new ObjectMapper();

    private static final String USERS_PATH="../localDb/user.json";
    public UserService(User user1) throws IOException {
        this.user=user1;
       loadUser();

    }
    public UserService() throws IOException{
        loadUser();
    }

    public List<User> loadUser() throws IOException{
        File users=new File(USERS_PATH);
        return  objmap.readValue(users, new TypeReference<List<User>>() {});
    }


    public boolean loginUser(){
        Optional<User> foundUser=userList.stream().filter(user1 ->{
            return user1.getUserName().equals(user.getUserName())
                    && userServiceUtil.checkPassword(user.getPassword(),user1.getHashedpw());
        }).findFirst();
        return foundUser.isPresent();
    }

    public boolean Signup(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch(IOException ex){
            return Boolean.FALSE;
        }
    }



    private void saveUserListToFile() throws IOException{
        File userFile=new File(USERS_PATH);
        objmap.writeValue(userFile,userList);
    }

    public void fetchBooking(){
        user.printTickets();
    }

    public boolean cancelBooking(String ticketId){
//        boolean removed=user.getTicketsBooked().removeIf(ticket ->
//                ticket.getTicketId().equals(ticketId)
//        );
//        return removed;
        Optional<Ticket> ticketToRemove = user.getTicketsBooked().stream()
                .filter(ticket -> ticket.getTicketId().equals(ticketId))
                .findFirst();

        if (ticketToRemove.isPresent()) {
            user.getTicketsBooked().remove(ticketToRemove.get());
            try {
                saveUserListToFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return true;
        }
        return false;
    }

    public List<Train> getTrains(String source,String destination){
        try{
            TrainService trainservice=new TrainService();
            return trainservice.searchTrains(source,destination);
        } catch (IOException e) {
            return new ArrayList<>();
        }
     }







}
