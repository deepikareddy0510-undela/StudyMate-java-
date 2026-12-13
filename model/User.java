
package model;

public class User {
    private String fullName;
    private String email;
    private String studentId;
    private String username;
    private String password;

    // Existing constructor — keeps compatibility with current code
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Constructor for all registration details
    public User(String fullName, String email, String studentId,
                String username, String password) {
        this.fullName = fullName;
        this.email = email;
        this.studentId = studentId;
        this.username = username;
        this.password = password;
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

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Validate user details
    public boolean isValid() {
        return username != null
                && !username.trim().isEmpty()
                && password != null
                && password.length() >= 4;
    }
}
