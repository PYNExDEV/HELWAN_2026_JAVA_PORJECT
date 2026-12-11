import java.util.*;
public class MetroDatabase {
    private List<user> users;
    private List<station> stations;
    private List<MetroLine> lines;
    private List<Train> trains;
    private List<Trip> trips;
    private List<Ticket> tickets;
    private User currentUser;
    public MetroDatabase(){
        this.users = new ArrayList<>();
        this.stations = new ArrayList<>();
        this.lines = new ArrayList<>();
        this.trains = new ArrayList<>();
        this.trips = new ArrayList<>();
        this.tickets = new ArrayList<>();
        this.currentUser = null;
    }
    public List<user> getUsers(){
        return users;
    }
    public List<Station> getStations(){
        return stations;
    }
    public List<MetroLine> getLines(){
        return lines;
    }
    public List<Train> getTrains(){
        return trains;
    }
    public List<Trip> getTrips(){
        return trips;
    }
    public List<Ticket> getTickets(){
        return tickets;
    }
    public User getCurrentUser(){
        return currentUser;
    }
    public void setCurrentUser(User currentUser){
        this.currentUser = currentUser;
    }
}
