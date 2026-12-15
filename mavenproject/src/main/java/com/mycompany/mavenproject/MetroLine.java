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
    
    public void addStations(Station s){
        stations.add(s);
    }
    
    public void removeStations(Station s){
        stations.remove(s);
    }
    
    public int getStationCountBetween(Station start, Station end){
        int startstation = 0;
        int endstation = 0;
        for( int i = 0 ; i < stations.size() ; i++){
            if(stations.get(i) == start ){
                startstation = i;
                for( int j = i ; j < stations.size() ; j++,i++){
                    if(stations.get(j) == end ) endstation = j;
                } 
            }
        }
        
        if(endstation == startstation){
            System.out.print("\nStart Startion & End Station Are The Same !\n");
            return -1;
        }
        
        return Math.abs( endstation - startstation ) - 1;
    }
    
 }
    
