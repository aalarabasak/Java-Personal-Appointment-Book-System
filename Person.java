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
public class Person {
    
    private String name;
    private int id;
    private ArrayList<Meeting> myMeetings;
    private ArrayList<Meeting> iOrganize;
    private static int count ;
    
    public Person(String name){
        
        this.name = name;
        this.id += count;
        count++;
        myMeetings = new ArrayList<>();
        iOrganize = new ArrayList<>();
    }

    public boolean equals(Person p){
        
        if(this.id == p.id && this.name == p.name){
            return true;
        }
        else{
            return false;
        }
            
        
    }

    public boolean addMeeting (Meeting m){
        
        if(findMeeting(m) == true){
            //if there is no another meeting, add to list
            myMeetings.add(m);
            return true; //successfully added
        }
        else{ 
            //if there is a metting returns false
            return false; 
        }
          
    }

    private boolean findMeeting (Meeting m){
        boolean result = true;
        for(int i = 0; i < myMeetings.size(); i++){
            Meeting b = myMeetings.get(i);
            if(b == m){
               result = false;
            }
            else{
               result = true;
            }
        }
        
        return result;
    }
    
    public void removeMeeting(Meeting a){
        myMeetings.remove(a);
    }
    
    public void organizeMeeting(Meeting e){
        iOrganize.add(e);
    }
    
    public void cancelMeeting(Meeting d){
         
        if(d.getHost().equals(this)){
             d.removeAllAttendees();
         }
         
   }

    public void displayMyMeetings(){
        
        for(int i = 0; i < myMeetings.size(); i++){
            Meeting m = myMeetings.get(i);
            MDate date_ = m.getDate();
            Person host_ = m.getHost();
            int day = date_.getDay();
            int month = date_.getMonth();
            int year = date_.getYear();
            System.out.println(m.getMeetingName() + " The date of the meeting is: " + date_.getDay() + "/" + date_.getMonth() + "/" + date_.getYear() 
           + " The host of the meeting is: " + host_.getName());
        }
        
    }
    
    
    public void displayMyOrganizations(){
        
        for(int i = 0; i < iOrganize.size(); i++){
            Meeting a = iOrganize.get(i);
            System.out.println("My meetings organized by me: ");
            System.out.println(a.getMeetingName() + " " + a.getDate().getDay() + "/" + a.getDate().getMonth() + "/" + a.getDate().getYear());
        }
        
    }

    public String toString(){
      return "User " + this.name + "with ID " + this.id + "has " + myMeetings.size() + "meetings to attend and " + iOrganize.size() 
              + "meetings organized. ";
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Meeting> getMyMeetings() {
        return myMeetings;
    }

    public ArrayList<Meeting> getiOrganize() {
        return iOrganize;
    }
    
    

    
   
    
    
    

    
   
    
    
    

    
    

    
    

   
   

    
    
}
