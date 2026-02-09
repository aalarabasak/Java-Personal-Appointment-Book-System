/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project1;




import java.util.ArrayList;

/**
 *
 * @author alara
 */
public class Meeting {
    
    private MDate date ;
    private ArrayList<Person> attendees;
    private final Person host;
    private boolean isOnline;
    private String location;
    private String url;
    private String meetingName;
    
    
    public Meeting(String meetingName, MDate date, Person host, boolean isOnline, String url, Person p){
        
        this.meetingName = meetingName;
        isOnline = true; //this meeting is online
        this.url = url;
        this.date = date;       
        this.host = host;
        attendees = new ArrayList<>();
        attendees.add(p);      
    } 
        
    public Meeting(String meetingName, MDate date, Person host, String location, boolean isOnline, Person p){
        this.meetingName = meetingName; 
        isOnline = false; //this meeting will be held on face to face
        this.location = location;
        this.date = date;
        this.host = host;
        attendees = new ArrayList<>();
        attendees.add(p);
    }

    public void addAttendee(Person p){
        
        for(int i = 0; i < attendees.size(); i++){
            if(attendees.get(i) != p){
                
                if(p.addMeeting(this)){
                    attendees.add(p);
                    break;
                }
                else{
                    System.out.println("There will be an another meeting at that time. ");
                }
            }
        }
    }
    
    public boolean removeAttendee(Person p){
        
        for(int i = 0; i < attendees.size(); i++){
            if(attendees.get(i) == p){
                attendees.remove(p);
                p.removeMeeting(this);
                break;
            }
        }
        return true;
        
    }
    
    public void removeAllAttendees(){
        
        for(int i = 0; i < attendees.size();i++){
            Person a = attendees.get(i);
            attendees.remove(a);
        }
        
        
       Person p = null;
        for(int i = 0; i < attendees.size(); i++){
            p = attendees.get(i);
            p.removeMeeting(this); 
        }
      
    }

    public String toString(){
       return "Host : " + this.host.getName() + "Date : " + date.getDay()+ "/" + date.getMonth() + "/" + date.getYear() 
               + "Is Online :" + this.isOnline + "Location : " + this.location + "List of Attendees: " + getAttendees(); 
    }

    public boolean equals(Meeting a){
        
        if(this.date == a.date && this.host == a.host && this.location == a.location && this.isOnline== a.isOnline
                && this.url == a.url && this.getAttendees() == a.getAttendees()){
            
            return true; //these meetings are same.
        }
        else{
            return false;
        }
        
    }
    
    
    public ArrayList<Person> getAttendees() {
        return attendees;
    }
    
    public MDate getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Person getHost() {
        return host;
    }

    public boolean isIsOnline() {
        return isOnline;
    }

    public boolean changeOnlineOrNot() {
        if(isOnline){
            return false; //changed to face to face meeting
        }
        else{
            return true; //changed to online meeting.
        }
    }

    public String getMeetingName() {
        return meetingName;
    }
    
    

    
    
    
    

    

    

    

    

    

    
    
    
    
}
