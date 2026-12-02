public class User {
    private String name;
    private int balance;

    public User(String uName, int ammount) {
        name = uName;
        balance = ammount;
    }

    /**
     * returns the name of the user
     */
    public String getName(){
        return name;
    }

    /**
     * Returns the balance in euros(double format)
     */
    public double getBalance() {
        return Computations.convertCentsToEur(balance);
    }
}
