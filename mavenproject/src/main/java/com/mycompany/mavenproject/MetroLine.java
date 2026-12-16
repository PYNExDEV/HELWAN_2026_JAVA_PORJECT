package com.mycompany.mavenproject;
import java.util.ArrayList;
import java.lang.Math;
import java.io.Serializable;
public class MetroLine implements Serializable {
    
    private String lineid;
    private String name;
    private ArrayList<Station> stations = new ArrayList<>();
    
    public MetroLine(String lineid, String name, Station s){
        this.lineid = lineid;
        this.name = name;
        this.stations.add(s);
    }
    public String getLineId() {
        return lineid;
    }

    public String getName() {
        return name;
    }
    
    public void addStations(Station s){
        stations.add(s);
    }
    
    public void removeStations(Station s){
        stations.remove(s);
    }
    
    public int getStationCountBetween(Station start, Station end){
        if (start == null || end == null) return -1;

        int startIndex = -1;
        int endIndex = -1;
        for (int i = 0; i < stations.size(); i++) {
            Station station = stations.get(i);
            if (station.getStationId().equals(start.getStationId())) startIndex = i;
            if (station.getStationId().equals(end.getStationId())) endIndex = i;
        }

        if (startIndex < 0 || endIndex < 0 || startIndex == endIndex) return -1;
        return Math.abs(endIndex - startIndex) - 1;
    }
    
 }
    
