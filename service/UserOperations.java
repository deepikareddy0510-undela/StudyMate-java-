

package service;

import model.User;

public interface UserOperations {

    boolean register(User user);

    boolean authenticate(String username, String password);
}
