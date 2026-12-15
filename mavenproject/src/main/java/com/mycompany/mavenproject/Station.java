public class Station {

    
    private String stationid;
    private String name;
    private String code;
    
    public Station(String stationid, String name, String code){
        this.stationid = stationid;
        this.name = name;
        this.code = code;
    }
    
    public String getStaionId(){
        return stationid;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public String getCode(){
        return code;
    }
    
    public void setCode(String code){
        this.code = code;
    }
    
    // matchesQuery incomplete
    public boolean matchesQuery(String keyword){
        // todo
        return true;
    }
}