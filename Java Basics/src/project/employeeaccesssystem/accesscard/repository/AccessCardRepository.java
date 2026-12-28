package project.employeeaccesssystem.accesscard.repository;

import project.employeeaccesssystem.accesscard.modal.AccessCard;
import project.employeeaccesssystem.accesscard.modal.ContractEmployeeCard;
import project.employeeaccesssystem.accesscard.modal.RegularEmployeeCard;
import project.employeeaccesssystem.accesscard.util.AccessCardUtil;


public class AccessCardRepository {

    public AccessCard[] createAccessCardList(){

        return new AccessCard[]{
                createAccessCard(
                        "EMP101", "Rahul Sharma", "IT",
                        "Level 1", 28, (byte) 8, (short) 30, true
                ),

                createAccessCard(
                        "EMP102", "Priya Verma", "HR",
                        "Level 3", 25, (byte) 6, (short) 15, true
                ),

                createAccessCard(
                        "EMP103", "Amit Kumar", "Finance",
                        "Level 1", 32, (byte) 4, (short) 0, false
                ),

                createAccessCard(
                        "EMP104", "Sneha Patel", "IT",
                        "Level 5", 27, (byte) 8, (short) 45, true
                ),

                createAccessCard(
                        "EMP105", "Vikash Singh", "Operations",
                        "Level 4", 30, (byte) 6, (short) 20, false
                )
        };
    }

    public AccessCard createAccessCard(String employeeId,String employeeName,String department, String accessLevel,int age,byte baseAccessHours, short extraAccessMinutes, boolean securityTrainingCompleted)
    {
        String cardNumber = AccessCardUtil.generateCardNumber();
        return new AccessCard(cardNumber,employeeId,employeeName,department, accessLevel , age , baseAccessHours,extraAccessMinutes,securityTrainingCompleted);
    }

    public AccessCard createTemporaryAccessCard(String employeeId,String employeeName)
    {
        AccessCard accessCard = new AccessCard();
        accessCard.setEmployeeId(employeeId);
        accessCard.setEmployeeName(employeeName);
        return accessCard;
    }

    public RegularEmployeeCard createRegularEmployeeCard(String employeeId,String employeeName,String department, String accessLevel,String permanentDeskNumber)
    {
        String cardNumber = AccessCardUtil.generateCardNumber();
        return new RegularEmployeeCard(cardNumber,employeeId,employeeName,department,accessLevel,permanentDeskNumber);
    }

    public ContractEmployeeCard createContractEmployeeCard(String employeeId, String employeeName, String department, String accessLevel, int contractDuration)
    {
        String cardNumber = AccessCardUtil.generateCardNumber();
        return new ContractEmployeeCard(cardNumber,employeeId,employeeName,department,accessLevel,contractDuration);
    }

}
