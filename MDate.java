/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project1;
import java.util.*;


/**
 *
 * @author alara
 */
public class MDate {
    
    private int day;
    private int month;
    private int year;
    private int timeZone = +3;
    private int hour;
    private int minute;
   
    
    
    public MDate(int day, int month, int year){
        
        this.day = day;
        this.month = month;
        this.year = year;
        
    } 
    
    public MDate(int day, int month, int year,int hour, int minute, int timeZone){
        
        this.day = day;
        this.month = month;
        this.year = year;
        this.timeZone = timeZone;
        this.hour = hour;
        this.minute = minute;
        
        
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

   
    public int getTimeZone() {
        return timeZone;
    }

    
    public void setTimeZone(int timeZone) {
        this.timeZone = timeZone;
    }

    
    public int getHour() {
        return hour;
    }

    
    public void setHour(int hour) {
        this.hour = hour;
    }

    
    public int getMinute() {
        return minute;
    }

    
    public void setMinute(int minute) {
        this.minute = minute;
    }

    
    
   
}
