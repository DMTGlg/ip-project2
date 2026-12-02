public class User {
    private String name;
    private int balance;

    public User(String uName, int ammount) {
        name = uName;
        balance = ammount;
    }

    public String getName(){
        return name;
    }

    public double getBalance() {
        return Computations.convertCentsToEur(balance);
    }
}
