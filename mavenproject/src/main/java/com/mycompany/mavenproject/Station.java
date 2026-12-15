package mavenproject.src.main.java.com.mycompany.mavenproject;
public class Station {

    
    private final String stationid;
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
    
    public boolean matchesQuery(String keyword){
        return keyword.equals(name);
    }
}
