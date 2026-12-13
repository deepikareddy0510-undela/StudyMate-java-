
package service;

import java.util.HashMap;
import java.util.Map;

import model.User;
import service.exception.InvalidUserException;

public class UserService implements UserOperations {

    private final Map<String, User> users = new HashMap<>();

    public void registerUser(User user) throws InvalidUserException {

        if (user == null || !user.isValid()) {
            throw new InvalidUserException(
                "Invalid user details. Username is required and password must contain at least 4 characters."
            );
        }

        String username = user.getUsername().trim().toLowerCase();

        if (users.containsKey(username)) {
            throw new InvalidUserException(
                "This username is already registered."
            );
        }
        

        // Check whether the email is already registered
        if (user.getEmail() != null && !user.getEmail().trim().isEmpty()) {
            for (User existingUser : users.values()) {
                if (existingUser.getEmail() != null
                        && existingUser.getEmail().equalsIgnoreCase(
                            user.getEmail().trim())) {
                    throw new InvalidUserException(
                        "This email address is already registered."
                    );
                }
            }
        }

        users.put(username, user);
    }

    @Override
    public boolean register(User user) {
        try {
            registerUser(user);
            return true;
        } catch (InvalidUserException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean authenticate(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        User user = users.get(username.trim().toLowerCase());

        return user != null
                && user.getPassword() != null
                && user.getPassword().equals(password);
    }
}
