package project.employeeaccesssystem.accesscard.modal;

public class AccessCard {
    private String employeeId;
    private String employeeName;
    private String department;
    private String accessLevel;
    private int age;
    private byte baseAccessHours;
    private short extraAccessMinutes;
    private boolean securityTrainingCompleted;
    private float totalAccessHours;
    private String cardNumber;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public byte getBaseAccessHours() {
        return baseAccessHours;
    }

    public void setBaseAccessHours(byte baseAccessHours) {
        this.baseAccessHours = baseAccessHours;
    }

    public short getExtraAccessMinutes() {
        return extraAccessMinutes;
    }

    public void setExtraAccessMinutes(short extraAccessMinutes) {
        this.extraAccessMinutes = extraAccessMinutes;
    }

    public boolean isSecurityTrainingCompleted() {
        return securityTrainingCompleted;
    }

    public void setSecurityTrainingCompleted(boolean securityTrainingCompleted) {
        this.securityTrainingCompleted = securityTrainingCompleted;
    }

    public float getTotalAccessHours() {
        return totalAccessHours;
    }

    public void setTotalAccessHours(float totalAccessHours) {
        this.totalAccessHours = totalAccessHours;
    }

    public String accessCardDetails() {
        return "Card Number: " + cardNumber + System.lineSeparator()
                + "Employee ID: " + getEmployeeId() + System.lineSeparator()
                + "Employee Name: " + getEmployeeName() + System.lineSeparator()
                + "Department: " + getDepartment() + System.lineSeparator()
                + "Access Level: " + getAccessLevel() + System.lineSeparator()
                + "Age: " + getAge() + System.lineSeparator()
                + "Base Access Hours: " + getBaseAccessHours() + System.lineSeparator()
                + "Extra Access Minutes: " + getExtraAccessMinutes() + System.lineSeparator()
                + "Security Training Completed: " + isSecurityTrainingCompleted() + System.lineSeparator()
                + "Total Access Duration in Minutes: " + calculateTotalAccessMinutes() + " minutes" + System.lineSeparator()
                + "Total Access Duration in Hours: " + calculateTotalAccessHours() + System.lineSeparator()
                + "Extended Access Eligibility: " + checkExtendedAccessEligibility() + System.lineSeparator();
    }

    //No-args Constructor
    public AccessCard() {
        setEmployeeId("Not Assigned");
        setEmployeeName("Unknown");
        setDepartment("General");
        setAccessLevel("Level1");
        setAge(18);
        setBaseAccessHours((byte) 8);
        setExtraAccessMinutes((short) 0);
        setSecurityTrainingCompleted(false);
        setTotalAccessHours(0.0F);
    }

    //Args constructor
    public AccessCard(String cardNumber, String employeeId, String employeeName, String Department, String accessLevel, int age, byte baseAccessHours, short extraAccessMinutes, boolean securityTrainingCompleted) {

        this.cardNumber = cardNumber;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = Department;
        this.age = age;
        this.accessLevel = accessLevel;
        this.baseAccessHours = baseAccessHours;
        this.extraAccessMinutes = extraAccessMinutes;
        this.securityTrainingCompleted = securityTrainingCompleted;

    }

    public AccessCard(String cardNumber, String employeeId, String employeeName, String department, String accessLevel){
        this.cardNumber = cardNumber;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.accessLevel = accessLevel;
    }

    public int calculateTotalAccessMinutes() {
        return (getBaseAccessHours() * 60) + getExtraAccessMinutes();
    }

    public float calculateTotalAccessHours() {
        int totalAccessMinutes = calculateTotalAccessMinutes();
        float totalAccessHour = totalAccessMinutes / 60.0f;
        setTotalAccessHours(totalAccessHour);
        return totalAccessHour;
    }

    public String checkExtendedAccessEligibility() {
        if (isSecurityTrainingCompleted() && getAge() >= 18 && getTotalAccessHours() >= 8) {
            return "Eligible for Extended Access";
        }
        return "Not Eligible for Extended Access";
    }

    public final String getCardCategory(){
        return "Employee Access Card";
    }


}
