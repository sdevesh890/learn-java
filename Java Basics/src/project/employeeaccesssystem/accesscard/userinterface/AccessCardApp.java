package project.employeeaccesssystem.accesscard.userinterface;

import project.employeeaccesssystem.accesscard.service.AccessCardService;

public class AccessCardApp {
    static void main(String[] args) {
        AccessCardService accessCardService = new AccessCardService();
//        AccessCardService accessCardService1 = new AccessCardService();
//
//        System.out.println("----- Employee Access Card Details -----");
//
//        accessCardService.fetchCardDetails("E101","Rahul Sharma","Infrastructure","Level 2",47, (byte) 7, (short) 90,true);
//
//        accessCardService1.fetchCardDetails("E102","Priya Nair","Cyber Security","Level 3", 17, (byte) 6, (short) 30,true);

//         accessCardService.fetchAllCardDetails();
//         accessCardService.fetchHighestAccessTimeCardDetails();

        accessCardService.fetchConfiguredCardDetails("E101","Rahul Sharma", "Infrastructure","Level2",47,(byte) 7, (short) 90, true);
        accessCardService.fetchTemporaryCardDetails("E104", "Neha Patil");
    }
}
