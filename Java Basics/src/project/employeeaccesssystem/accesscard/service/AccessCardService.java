package project.employeeaccesssystem.accesscard.service;

import project.employeeaccesssystem.accesscard.modal.AccessCard;
import project.employeeaccesssystem.accesscard.modal.ContractEmployeeCard;
import project.employeeaccesssystem.accesscard.modal.RegularEmployeeCard;
import project.employeeaccesssystem.accesscard.repository.AccessCardRepository;

public class AccessCardService {

    private final AccessCardRepository accessCardRepository = new  AccessCardRepository();

    public void fetchCardDetails(String employeeId,String employeeName,String department,String accessLevel, int age, byte baseAccessHours, short extraAccessMinutes, boolean securityTrainingCompleted){
        AccessCard accessCard = accessCardRepository.createAccessCard(employeeId,employeeName,department,accessLevel,age, baseAccessHours, extraAccessMinutes,  securityTrainingCompleted);
        System.out.println(accessCard.accessCardDetails());

    }

//    public String fetchRegularCardDetails(String employeeId,String employeeName,String department,String accessLevel,String permanentDeskNumber){
//
//        RegularEmployeeCard employeeCard = accessCardRepository.createRegularEmployeeCard(employeeId,employeeName,department,accessLevel,permanentDeskNumber);
//
//        return employeeCard.accessCardDetails();
//    }
//
//    public String fetchContractCardDetails(String employeeId,String employeeName,String department,String accessLevel, int contractDuration){
//
//        ContractEmployeeCard employeeCard = accessCardRepository.createContractEmployeeCard(employeeId,employeeName,department,accessLevel,contractDuration);
//
//        return employeeCard.accessCardDetails();
//    }

    public String fetchCardDetails(AccessCard card){
        return card.getCardCategory() + System.lineSeparator() + card.accessCardDetails();
    }

    public void fetchAllCardDetails(){
        AccessCard[] cardList = accessCardRepository.createAccessCardList();
        for(AccessCard accessCard : cardList) {
           System.out.println(accessCard.accessCardDetails());
        }
    }

    public void fetchHighestAccessTimeCardDetails() {

        AccessCard[] cardList = accessCardRepository.createAccessCardList();

        if (cardList == null || cardList.length == 0) {
            System.out.println("No access card details available");
            return;
        }

        int highestAccessHours = Integer.MIN_VALUE;
        AccessCard employeeDetails = null;

        for (AccessCard accessCard : cardList) {

            int accessHours = accessCard.calculateTotalAccessMinutes();

            if (accessHours > highestAccessHours) {
                highestAccessHours = accessHours;
                employeeDetails = accessCard;
            }
        }

        System.out.println("Employee with Highest Access Time");

        if (employeeDetails != null) {
            System.out.println(employeeDetails.accessCardDetails());
        }
    }

    public void fetchConfiguredCardDetails(String employeeId, String employeeName, String department, String accessLevel, int age, byte baseAccessHours, short extraAccessMinutes, boolean securityTrainingCompleted){

        AccessCard cardDetails = accessCardRepository.createAccessCard(employeeId,employeeName,department,accessLevel,age,baseAccessHours,extraAccessMinutes,securityTrainingCompleted);

        System.out.println(cardDetails.accessCardDetails());
    }

    public void fetchTemporaryCardDetails(String employeeId, String employeeName)
    {
       AccessCard cardDetails = accessCardRepository.createTemporaryAccessCard(employeeId,employeeName);
       System.out.println(cardDetails.accessCardDetails());
    }


}
