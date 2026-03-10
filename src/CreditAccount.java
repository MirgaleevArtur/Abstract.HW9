public class CreditAccount extends Account {

    private final long limit;

    public CreditAccount(long limit) {
        this.limit = limit;
    }

    @Override
    boolean add(long amount) {
        if (amount <= 0) {
            return false;
        }
        long newBalance = balance + amount;

        if (newBalance > 0) {
            return false;

        }
        balance = newBalance;
        return true;
    }

    @Override
    boolean pay(long amount) {
        if (amount <= 0){
            return false;
        }
        long newBalance = balance - amount;

        if (newBalance < limit){
            return false;
        }

        balance = newBalance;
        return true;
    }
}
