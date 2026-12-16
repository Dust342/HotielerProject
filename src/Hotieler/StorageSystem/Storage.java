package Hotieler.StorageSystem;

import Hotieler.Definement.CivilianClient;
import Hotieler.Definement.CompanyClient;
import Hotieler.Definement.Room;
import Hotieler.Definement.StaffClient;

import java.util.ArrayList;

public class Storage {
    CompanyClient COM1 = new CompanyClient("Alark", "Bartward29",15.5 ," ");
    CompanyClient COM2 = new CompanyClient("Alark", "Bartward29",15.5 ," ");
    CompanyClient COM3 = new CompanyClient("Alark", "Bartward29",15.5 ," ");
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
}