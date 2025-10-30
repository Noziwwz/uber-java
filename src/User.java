public class User {
    private int id;
    private String fullName;
    private String location;
    private double balance;
    private double distance;

    public User(int id, String fullName, String location, double balance0) {
        this.id = id;
        this.fullName = fullName;
        this.location = location;
        this.balance = balance;
        this.distance = 0;
    }
    public int getId() { return id;}
    public String getFullName() {return fullName;}
    public String getLocation() {return location;}
    public double getBalance() {return balance;}
    public double getDistance() {return distance;}




    public void setLocation(String location) { this.location = location ;}
    public void setDistance(double distance) { this.distance = distance;}

    public void deduBalance(double amount) {
        if (this.balance >= amount ) {
            this.balance -= amount;
            return;
        }
        return false;

    }
        public void  addBalance(double amount) {
        this.balance += amount;
        }
}
        public String toString() {
           return String.format("User #%d: %s ")

        }


