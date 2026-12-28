package project.employeeaccesssystem.accesscard.util;

public class AccessCardUtil {
    private static final String CARD_PREFIX = "DEV-CARD-";
    static int cardCounter = 1000;
    public static String generateCardNumber() {
        cardCounter++;
        return CARD_PREFIX + cardCounter; //DEV-CARD-1000
    }
}
