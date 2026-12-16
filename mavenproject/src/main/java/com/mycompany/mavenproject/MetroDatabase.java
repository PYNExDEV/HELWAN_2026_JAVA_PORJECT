package com.mycompany.mavenproject;
import java.util.*;
import java.io.*;
public class MetroDatabase {
    private List<User> users;
    private List<Station> stations;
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
    public void saveData(){
        try(
              FileOutputStream f = new FileOutputStream("metrodb.dat");
              ObjectOutputStream out = new ObjectOutputStream(f);
                )
        {
            out.writeObject(users);
            out.writeObject(stations);
            out.writeObject(lines);
            out.writeObject(trains);
            out.writeObject(trips);
            out.writeObject(tickets);
        } catch (IOException e){
            System.out.println("Error saving data: "+ e.getMessage());
        }
    }

    public void loadData(){
        File file = new File("metrodb.dat");
        if(!file.exists()){
            users.add(new Admin(1, "SysAdmin", "admin", "admin123", "A-01"));
            users.add(new Staff(2, "Test Staff", "staff", "staff123", "C-05"));
            Station s1 = new Station("S1", "Central", "CEN");
            Station s2 = new Station("S2", "University", "UNI");
            MetroLine line = new MetroLine("L1", "Test Line", s1);
            line.addStations(s2);
            Train train = new Train("T1", 100, ServiceStatus.SCHEDULED);
            stations.add(s1);
            stations.add(s2);
            lines.add(line);
            trains.add(train);
            saveData();
            return;
        }
       try (
               FileInputStream f = new FileInputStream(file);
               ObjectInputStream in = new ObjectInputStream(f);
               ){
           users = (List<User>) in.readObject();
           stations = (List<Station>) in.readObject();
           lines = (List<MetroLine>) in.readObject();
           trains = (List<Train>) in.readObject();
           trips = (List<Trip>) in.readObject();
           tickets = (List<Ticket>) in.readObject();
       } catch(IOException | ClassNotFoundException e){
           System.out.println("Error loading data: " + e.getMessage());
       }
    }
    public List<User> getUsers(){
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
