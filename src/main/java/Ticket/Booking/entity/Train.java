package Ticket.Booking.entity;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Train {

    private String trainId;
    private String trainName;
    private List<List<Integer>> seats;
    private Map<String,String>  stationsTime;
    private List<String> stations;

    public Train() {
    }

    public Train(String trainId, String trainName, List<List<Integer>> seats, Map<String, String> stationsTime, List<String> stations) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.seats = seats;
        this.stationsTime = stationsTime;
        this.stations = stations;
    }

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public Map<String, String> getStationsTime() {
        return stationsTime;
    }

    public void setStationsTime(Map<String, String> stationsTime) {
        this.stationsTime = stationsTime;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }
}
