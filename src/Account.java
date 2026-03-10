abstract public class Account {

    long balance;

    abstract boolean add(long amount);

    abstract boolean pay(long amount);

    public boolean transfer(Account account, long amount) {

        if (this.pay(amount)) {
            if (account.add(amount)) {
                return true;
            } else {
                add(amount);
                return false;
            }
        }
        return false;
    }

    public long getBalance(){
        return balance;
    }
}
