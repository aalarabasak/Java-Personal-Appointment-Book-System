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
public class TestClass {

    private static Scanner input;
    private static Scanner scn;
    private static ArrayList<Person> userList;
    private static Person currentPerson = null;
    private static ArrayList<Meeting> allMeetings;

    public static void main(String[] args) {
        input = new Scanner(System.in);
        scn = new Scanner(System.in);
        userList = new ArrayList<>();
        allMeetings = new ArrayList<>();

        System.out.println("Create a list of users, -1 to continue with menu ");

        String userName;

        boolean check = false;
        Person p = null;
        int i = 0;

        while (!check) {

            System.out.println("Enter username: ");
            userName = input.next();

            if ("-1".equals(userName)) {
                check = true;
            } else {
                p = new Person(userName);
                userList.add(i, p);
                i++;
            }

        }

        boolean a = true;

        while (a) {

            System.out.println("0. Login ");
            System.out.println("1. Create/Host new Meeting ");
            System.out.println("2. Cancel a meeting ");
            System.out.println("3. Attend an existing meeting ");
            System.out.println("4. Leave a meeting ");
            System.out.println("5. Display My Meetings ");
            System.out.println("6. Display Meetings organized by me ");
            System.out.println("7. Logout ");
            System.out.println("8. Exit ");

            System.out.println("Choose action: ");
            int act = input.nextInt();


            if (act == 0) {
                System.out.println("Your choice: 0 ");
                System.out.println("Enter user name to login: ");
                userName = input.next();
                currentPerson = new Person(userName);
                
                
                for(int index = 0; index < userList.size(); index++){
                    Person pe = userList.get(index);
                    if(pe.getName().equals(currentPerson.getName())){
                        currentPerson = pe;
                        break;
                    }
                }
            } 
            else if (act == 1) {
                System.out.println("Your choice: 1 ");
                createMeeting();
            } 
            else if (act == 2) {
                System.out.println("Your choice: 2 ");
                cancelMeeting();
            } 
            else if (act == 3) {
                System.out.println("Your choice: 3 ");
                attendMeeting();
            } 
            else if (act == 4) {
                System.out.println("Your choice: 4 ");
                leaveMeeting();
            } 
            else if (act == 5) {
                System.out.println("Your choice: 5 ");
                displayMyMeetings();
            } 
            else if (act == 6) {
                System.out.println("Your choice: 6 ");
                displayMeetingsOrganizedByMe();
            } 
            else if (act == 7) {
                System.out.println("Your choice: 7 ");
                logout();
            } 
            else {
                System.out.println("Your choice: 8 ");
                System.out.println("bye");
                a = false;
            }
        }
    }

    public static void createMeeting()   {

        System.out.println("Enter name of the meeting: ");
        String nameOfMeeting = input.next();

        System.out.println("Enter date of the meeting: ");
        String dateOfMeeting = input.next();

        String day_ = dateOfMeeting.substring(0, 2);
        int day = Integer.parseInt(day_);

        String month_ = dateOfMeeting.substring(3, 5);
        int month = Integer.parseInt(month_);

        String year_ = dateOfMeeting.substring(6, 10);
        int year = Integer.parseInt(year_);

        MDate date = new MDate(day, month, year);
       

        System.out.println("Would you like this meeting to be face to face or online ? ");
        String answer = scn.nextLine();
        boolean isOnline;
        
        if(answer.equals("face to face")){
            isOnline = false;
            System.out.println("Enter location of this meeting: ");
            String location = input.next();
            System.out.println("Enter an attendee name in order to create a meeting: ");
            String attendee_name = input.next();
            Person friend = new Person(attendee_name);
            Meeting m = new Meeting(nameOfMeeting, date, currentPerson, location, false , friend);
            currentPerson.organizeMeeting(m);
            currentPerson.addMeeting(m);
            allMeetings.add(m);
            friend.addMeeting(m);
            System.out.println(nameOfMeeting + " " + day + "/" + month + "/" + year + " created successfully ");
        } 
        else {
            isOnline = true;
            System.out.println("Enter URL address of this meeting: ");
            String url= scn.nextLine();
            System.out.println("Enter an attendee name in order to create a meeting: ");
            String attendee_name = input.next();
            Person friend = new Person(attendee_name);
            Meeting m = new Meeting(nameOfMeeting, date, currentPerson, true, url, friend);
            currentPerson.organizeMeeting(m);
            currentPerson.addMeeting(m);
            allMeetings.add(m); 
            friend.addMeeting(m);
            System.out.println(nameOfMeeting + " " + day + "/" + month + "/" + year + " created successfully ");
        }
        
        

    }

    public static void cancelMeeting() {
        Meeting a = null;
        for (int i = 0; i < allMeetings.size(); i++) {
            a = allMeetings.get(i);
            if (currentPerson.equals(a.getHost())) {
                displayMeetingsOrganizedByMe();
                System.out.println("Enter meeting name to be cancelled: ");
                String meeting_name = input.next();
                
                if(meeting_name.equals(a.getMeetingName())){
                    currentPerson.removeMeeting(a);
                    currentPerson.cancelMeeting(a);
                    allMeetings.remove(a);
                    System.out.println("All attendees of " + meeting_name + " have been removed." + meeting_name + " is cancelled. ");
                    break;
                }

                
            } else {
                System.out.println("You are not host. ");
                break;
            }
        }

    }

    public static void attendMeeting() {

        displayAllMeetings();
        System.out.println("Would you like to attend any of these meetings ? (Yes or No) ");
        String yesOrNo = input.next();

        if ("yes".equals(yesOrNo)) {
            System.out.println("Event name you would like to attend: ");
            String meeting_name = input.next();
            Meeting m = null;

            for (int i = 0; i < allMeetings.size(); i++) {

                m = allMeetings.get(i);
                if (meeting_name.equals(m.getMeetingName())) {
                    m.addAttendee(currentPerson);
                    currentPerson.addMeeting(m);
                    System.out.println("Ok, the meeting has been added to your agenda. ");
                    break;
                }

            }
            
        } else {
            System.out.println("The meeting you wanted to attend could not be found. ");
        }

    }

    public static void leaveMeeting() {

        displayMyMeetings();
        System.out.println("Event name you would like to leave: ");
        String meeting_name = input.next();

        Meeting m = null;
        for (int i = 0; i < allMeetings.size(); i++) {
            m = allMeetings.get(i);
            if (meeting_name.equals(m.getMeetingName())) {
                m.removeAttendee(currentPerson);
                System.out.println("You have been removed from this meeting. ");
                break;
            }
        }

    }

    public static void displayMeetingsOrganizedByMe() {
        
        if(currentPerson.getiOrganize().size() == 0){
            System.out.println("There is no meeting that you created. ");
        }
        else{
            currentPerson.displayMyOrganizations();
        }
        
        
    }

    public static void displayMyMeetings() {

        
        if(currentPerson.getMyMeetings().size() == 0){
            System.out.println("Your agenda is empty. ");
        }
        else{
            currentPerson.displayMyMeetings();
        }
       
        
    }
    
    public static void logout(){
        
        if(currentPerson != null){
            currentPerson = null;
            System.out.println("You logged out. ");
        }
        else{
            System.out.println("You have to login first. ");
        }
    }
     
    public static void displayAllMeetings(){

        for(int i = 0; i < allMeetings.size(); i++){
            Meeting m = allMeetings.get(i);
            int day = m.getDate().getDay();
            int month = m.getDate().getMonth();
            int year = m.getDate().getYear();
            System.out.println(m.getMeetingName() + " " + day + "/" + month + "/" + year );
        }
    }   
 }

   

