package steps;




public class User {
    private String userName;
    private String password;
    private int rollNo;
    private boolean isCheck;


    public User(String userName, String password, Integer rollNo, boolean isCheck) {
        this.userName = userName;
        this.password = password;
        this.rollNo = rollNo;
        this.isCheck = isCheck;
    }

    public String getUserName() {
        return userName;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getPassword() {
        return password;
    }

    public boolean isCheck() {
        return isCheck;
    }
}
