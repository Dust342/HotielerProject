import Hotieler.Definement.CivilianClient;
import Hotieler.Definement.CompanyClient;
import Hotieler.Definement.Room;
import Hotieler.Definement.StaffClient;
import java.util.Scanner;
import Hotieler.StorageSystem.Storage;

import static java.lang.System.exit;

Scanner scanner = new Scanner(System.in);
String olduser;
String oldpassword;
String newuser;
String newpassword;
double newbalance;
public ArrayList<CompanyClient> CompanyCount;
public ArrayList<CivilianClient> CivilianCount;
public ArrayList<Room> RoomCount;
public ArrayList<StaffClient> Staffcount;
void main() {
    System.out.println("Would you like to Sign in or Log in?" +
            " \n1 - Sign in" +
            "\n2 - Log in");
    String answer1 = scanner.next();
    if (answer1.equals("1")) {
        login();
    }
    if (answer1.equals("2")) {
        signin();
    }
}

void signin() {
    System.out.println("Please insert your Username");
    newuser = scanner.next();
    System.out.println("Please insert your Password");
    newpassword = scanner.next();
    newbalance = 0.0;
}

void login() {
    System.out.println("Please insert your Username");
    olduser = scanner.next();
    System.out.println("Please insert your Password");
    oldpassword = scanner.next();
    logincheck();
}

void logincheck() {
    for (CompanyClient customer : CompanyCount) {
        if (olduser.equalsIgnoreCase((CompanyClient.getUser()))) {
            if (oldpassword.equalsIgnoreCase((CompanyClient.getPassword()))) {
                CompanyAccountUse();
            } else {
                System.out.println("Password incorrect, please try again.");
                exit(0);
            }
        } else {
            System.out.println("No account found, please try again.");
        }
    }
}
void CompanyAccountUse() {
    System.out.println("Which room would you like to purchase?" +
            " \n1 - Conference" +
            "\n2 - Suite");
    String answer2 = scanner.next();
    if (answer2.equals("1")) {
        System.out.println("Please select the Conference room you wish to purchase");
    }
    if (answer2.equals("2")) {
        System.out.println("Please select the Suite you wish to purchase");
    }
}