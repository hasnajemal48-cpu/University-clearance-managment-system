public class User {

    private String userID;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private String status;

    /**
     * Default constructor
     */
    public User() {
    }

    // Getters and Setters

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean login() {
        // TODO implement here
        return false;
    }

    public void logout() {
        // TODO implement here
    }

    public void updateProfile() {
        // TODO implement here
    }
}