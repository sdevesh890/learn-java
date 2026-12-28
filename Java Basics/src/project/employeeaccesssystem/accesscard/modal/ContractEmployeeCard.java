package project.employeeaccesssystem.accesscard.modal;

public class ContractEmployeeCard extends AccessCard {
    private int contractDuration;

    public int getContractDuration() {
        return contractDuration;
    }
    public void setContractDuration(int contractDuration) {
        this.contractDuration = contractDuration;
    }

    public ContractEmployeeCard(String cardNumber,String employeeId,String employeeName,String department, String accessLevel,int contractDuration) {
        super(cardNumber,employeeId,employeeName,department,accessLevel);
        this.contractDuration = contractDuration;
    }

    @Override
    public String accessCardDetails(){
        return "Contract Employee Card"+System.lineSeparator() +  super.accessCardDetails() + "Contract Duration: " + getContractDuration() + System.lineSeparator();
    }
}