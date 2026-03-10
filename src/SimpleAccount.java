public class SimpleAccount extends Account {

    @Override
    boolean add(long amount) {
        balance = amount + balance;
        return true;
    }

    @Override
    boolean pay(long amount) {
        if (balance > 0) {
            balance = balance - amount;
            return true;
        }

        return false;
    }
}
