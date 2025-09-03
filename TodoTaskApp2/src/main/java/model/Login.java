package model;

public class Login {
    private String userId;
    private String userPass;

    public Login(String userId, String userPass) {
        this.userId = userId;
        this.userPass = userPass;
    }

    public String getUserId() { return userId; }
    public String getUserPass() { return userPass; }
}