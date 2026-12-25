package project.employeeaccesssystem.accesscard.util;

public class AccessCardUtil {
    static int cardCounter = 1000;
    public static String generateCardNumber() {
        cardCounter++;
        return "DEV-CARD-" + cardCounter; //DEV-CARD-1000
    }
}
