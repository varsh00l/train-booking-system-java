package Ticket.Booking.Service;

import Ticket.Booking.entity.Train;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {
    private Train train;
    private List<Train> trainList;
    private ObjectMapper objmap=new ObjectMapper();
    private static final String TRAIN_PATH="../localDb/train.json";

    public TrainService(Train train1) throws IOException {
        this.train=train1;
        LoadTrains();
    }
    public TrainService() throws IOException{
        LoadTrains();
    }
    public List<Train> LoadTrains() throws IOException{
        File trains=new File(TRAIN_PATH);
        return objmap.readValue(trains, new TypeReference<List<Train>>(){});
    }

    public List<Train> searchTrains(String source, String Destination){
        return trainList.stream().filter(train->validtrain(train,source,Destination)).collect(Collectors.toList());
    }

    public boolean validtrain(Train train,String source,String destination){
        List<String> stationOrder=train.getStations();

        int sourceIndex=stationOrder.indexOf(source.toLowerCase());
        int destinationIndex=stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex!=-1 && destinationIndex !=-1 && sourceIndex<destinationIndex;
    }

}
