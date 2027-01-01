import Hotieler.Definement.CivilianClient;
import Hotieler.Definement.CompanyClient;
import Hotieler.Definement.Room;
import Hotieler.Definement.StaffClient;
import java.util.Scanner;
import Hotieler.StorageSystem.BaseStorage;
import java.io.File;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import static java.lang.System.exit;
// this comment will prove that changes from my PC are being uploaded to the main git

Scanner scanner = new Scanner(System.in);
String olduser;
String oldpassword;
String newuser;

FileWriter writer1;
FileWriter writer2;
FileWriter writer3;
FileWriter writer4;
boolean CompanyAffiliate = false;
String newpassword;
double newbalance;
public ArrayList<CompanyClient> CompanyCount;
public ArrayList<CivilianClient> CivilianCount;
public ArrayList<Room> RoomCount;
public ArrayList<StaffClient> Staffcount;
void main() {
    try {
        writer1 = new FileWriter("CivilianCSV.txt");
        writer2 =  new FileWriter("CompanyCSV.txt");
        writer3 = new FileWriter("StaffCSV.txt");
        writer4 = new FileWriter("RoomCSV.txt");
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    RoomCount = new ArrayList<>();
    CivilianCount = new ArrayList<>();
    CompanyCount = new ArrayList<>();
    Staffcount = new ArrayList<>();
    CompanyClient COM1 = new CompanyClient("Alark", "Bartward29",240.2 ," ");
    CompanyClient COM2 = new CompanyClient("Paulty", "forward1",1000.4 ," ");
    CompanyClient COM3 = new CompanyClient("Manking", "sixtytwoseven3",2000000 ," ");
    CivilianClient CIV1 = new CivilianClient("Mark", "Sevenone29", 123.4, "");
    CivilianClient CIV2 = new CivilianClient("bare", "threetwoone", 2.4, "");
    CivilianClient CIV3 = new CivilianClient("gakart", "sixone3", 12341.4, "");
    StaffClient STF1 = new StaffClient("Hark" ,"Littlethree5");
    StaffClient STF2 = new StaffClient("hailey" ,"buddyboytwo");
    Room RM1 = new Room("Suite" , 1500,1, 4);
    Room RM2 = new Room("Suite" , 1000,2, 2);
    Room RM3 = new Room("Suite" , 2500,3, 3);
    Room RM4 = new Room("Suite" , 2000,4, 2);
    Room RM5 = new Room("Conference" , 200,5, 12);
    Room RM6 = new Room("Conference" , 100,6, 4);
    CompanyCount.add(COM1);
    CompanyCount.add(COM2);
    CompanyCount.add(COM3);
    CivilianCount.add(CIV1);
    CivilianCount.add(CIV2);
    CivilianCount.add(CIV3);
    Staffcount.add(STF1);
    Staffcount.add(STF2);
    RoomCount.add(RM1);
    RoomCount.add(RM2);
    RoomCount.add(RM3);
    RoomCount.add(RM4);
    RoomCount.add(RM5);
    RoomCount.add(RM6);
    try {
        String CivilianCSV = String.valueOf(CivilianCount);
        String CompanyCSV = String.valueOf(CompanyCount);
        String StaffCSV = String.valueOf(Staffcount);
        String RoomCSV = String.valueOf(RoomCount);
        writer1.write(CivilianCSV);
        writer2.write(CompanyCSV);
        writer3.write(StaffCSV);
        writer4.write(RoomCSV);
        writer1.flush();
        writer2.flush();
        writer3.flush();
        writer4.flush();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    System.out.println("Would you like to Sign in or Log in?" +
            " \n1 - Sign in" +
            "\n2 - Log in");
    String answer1 = scanner.next();
    if (answer1.equals("2")) {
        login();
    }
    if (answer1.equals("1")) {
        signin();
    }
}

// Sign In Inputs
void signin() {
    System.out.println("Please insert your Username");
    newuser = scanner.next();
    System.out.println("Please insert your Password");
    newpassword = scanner.next();
    newbalance = 0.0;
}

// Log in Inputs
private void login() {
    System.out.println("Please insert your Username");
    olduser = scanner.next();
    System.out.println("Please insert your Password");
    oldpassword = scanner.next();
    logincheck();
}

// Scans the list of accounts for usernames and passwords that match the inputs
public void logincheck() {
    for (CompanyClient CompCount : CompanyCount) {
        if (olduser.equals(CompCount.getUser())) {
            if (oldpassword.equals(CompCount.getPassword())) {
                CompanyAffiliate = true;
                AccountUse();
            } else {
                for (CivilianClient CivCount : CivilianCount) {
                    if (olduser.equals(CivCount.getUser())) {
                        if (oldpassword.equals(CivCount.getPassword())) {
                            CompanyAffiliate = false;
                            AccountUse();
                        } else {
                            for (StaffClient StaffCount : Staffcount) {
                                if (olduser.equals(StaffCount.getUser())) {
                                    if (oldpassword.equals(StaffCount.getPassword())) {
                                        StaffAccountUse();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
        void StaffAccountUse() {

        }
// the functions of the base user account
        void AccountUse () {
            System.out.println("Which room would you like to purchase?" +
                    " \n1 - Conference" +
                    "\n2 - Suite");
            String answer2 = scanner.next();
            if (answer2.equals("1")) {
                System.out.println("Please select the Conference room you wish to purchase");
                for (Room Conferencecheck : RoomCount) {
                    if (Conferencecheck.getRoomType().equals("Conference")) {
                        System.out.println(Conferencecheck.getRoomnumber());
                        System.out.println("Conference");
                    }
                }
            } else {
                if (answer2.equals("2")) {
                    System.out.println("Please select the Suite room you wish to purchase");
                    for (Room Conferencecheck : RoomCount) {
                        if (Conferencecheck.getRoomType().equals("Suite")) {
                            System.out.println(Conferencecheck.getRoomnumber());
                            System.out.println("Suite");
                        }
                    }
                }
            }
            System.out.println("Password incorrect, please try again.");
            exit(0);
        }