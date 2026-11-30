public class User {
    private String name;
    private int balance;

    public User(String uName){
        name = uName;
        balance = 0;
    }

    public User(String uName, int ammount){
        name = uName;
        balance = ammount;
    }

    public String getName(){
        return name;
    }

    public int getBalance(){
        return balance;
    }
}
