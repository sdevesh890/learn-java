package project.employeeaccesssystem.accesscard.modal;

public class RegularEmployeeCard extends AccessCard {
    private String permanentDeskNumber;

    public String getPermanentDeskNumber() {
        return permanentDeskNumber;
    }

    public void setPermanentDeskNumber(String permanentDeskNumber) {
        this.permanentDeskNumber = permanentDeskNumber;
    }

    public RegularEmployeeCard(String cardNumber,String employeeId,String employeeName,String department,String accessLevel,String permanentDeskNumber) {
        super(cardNumber,employeeId,employeeName,department,accessLevel);
        this.permanentDeskNumber = permanentDeskNumber;
    }

    @Override
    public String accessCardDetails(){
        return "Regular Employee Card"+System.lineSeparator() + super.accessCardDetails() + "Desk Number: " + getPermanentDeskNumber() + System.lineSeparator();
    }

}
