package project.employeeaccesssystem.accesscard.userinterface;

import project.employeeaccesssystem.accesscard.modal.AccessCard;
import project.employeeaccesssystem.accesscard.modal.RegularEmployeeCard;
import project.employeeaccesssystem.accesscard.repository.AccessCardRepository;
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

//        accessCardService.fetchConfiguredCardDetails("E101","Rahul Sharma", "Infrastructure","Level2",47,(byte) 7, (short) 90, true);
//        accessCardService.fetchTemporaryCardDetails("E104", "Neha Patil");

//        System.out.println( accessCardService.fetchRegularCardDetails("E101","Rahul Sharma","Infrastructure","Level 2","D-101"));
//
//        System.out.println(accessCardService.fetchContractCardDetails("E101","Rahul Sharma","Infrastructure","Level 2",12));

        AccessCardRepository accessCardRepository = new AccessCardRepository();

        AccessCard card = accessCardRepository.createRegularEmployeeCard("E101","Rahul Sharma","Infrastructure","Level 2","D-101");

        System.out.println(accessCardService.fetchCardDetails(card));


    }
}
