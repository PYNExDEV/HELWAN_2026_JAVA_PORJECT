package com.mycompany.mavenproject;
import java.io.Serializable;
public class Train implements Serializable {
    
    private String trainid;
    private int capacity;
    private ServiceStatus status;
    
    public Train(String trainid, int capacity, ServiceStatus status){
        this.trainid = trainid;
        this.capacity = capacity;
        this.status = status;
    }
    
    public String getTrainId(){
        return trainid;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
    
    public ServiceStatus getServiceStatus(){
        return status;
    }
    
    public void setServiceStatus(ServiceStatus status){
        this.status = status;
    }
}
