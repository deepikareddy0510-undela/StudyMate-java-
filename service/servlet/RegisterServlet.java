
package service.servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.User;
import service.UserService;
import service.exception.InvalidUserException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String registerPage = request.getContextPath()
                + "/ui/register.html";

        if (isEmpty(email) || isEmpty(username)
                || isEmpty(password) || isEmpty(confirmPassword)) {

            redirectWithMessage(response, registerPage,
                    "error", "Please fill in all required fields.");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            redirectWithMessage(response, registerPage,
                    "error", "Please enter a valid email address.");
            return;
        }

        if (password.length() < 4) {

            redirectWithMessage(response, registerPage,
                    "error", "Password must contain at least 4 characters.");
            return;
        }

        if (!password.equals(confirmPassword)) {

            redirectWithMessage(response, registerPage,
                    "error", "Passwords do not match.");
            return;
        }

        UserService userService =
                (UserService) getServletContext()
                        .getAttribute("userService");

        if (userService == null) {
            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "User service is not initialized."
            );
            return;
        }

        User user = new User(
                "",
                email.trim(),
                "",
                username.trim(),
                password
        );

        try {

            userService.registerUser(user);

            redirectWithMessage(response, registerPage,
                    "success", "Your StudyMate account has been created!");

        } catch (InvalidUserException e) {

            redirectWithMessage(response, registerPage,
                    "error", e.getMessage());
        }
    }

    private void redirectWithMessage(
            HttpServletResponse response,
            String page,
            String status,
            String message) throws IOException {

        String encodedMessage = URLEncoder.encode(
                message == null ? "" : message,
                StandardCharsets.UTF_8
        );

        response.sendRedirect(
                page + "?status=" + status + "&message=" + encodedMessage
        );
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
