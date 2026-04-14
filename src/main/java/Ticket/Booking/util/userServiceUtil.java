package Ticket.Booking.util;

import org.mindrot.jbcrypt.BCrypt;

public class userServiceUtil {

       public static String hashPassword(String plainpassword){
           return BCrypt.hashpw(plainpassword,BCrypt.gensalt());
       }

       public static  boolean checkPassword(String plainpassword,String hashedpass){
           return BCrypt.checkpw(plainpassword,hashedpass);
       }
}
