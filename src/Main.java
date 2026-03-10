import logger.Logger;
import logger.SimpleLogger;
import logger.SmartLogger;

public class Main {
    public static void main(String[] args) {

        SimpleAccount simple = new SimpleAccount();
        simple.add(5000);
        simple.pay(2000);
        System.out.println("Simple balance: " + simple.getBalance());

        CreditAccount credit = new CreditAccount(-10000);
        credit.pay(3000);
        System.out.println("Credit balance: " + credit.getBalance());

        simple.transfer(credit, 1000);

        SimpleLogger simpleLogger = new SimpleLogger();
        simpleLogger.log("Время вызова");

        SmartLogger smartLogger = new SmartLogger();
        smartLogger.log("123");
        smartLogger.log("error");
        smartLogger.log("123");
    }
}