
package service.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import service.UserService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        UserService userService =
            (UserService) getServletContext()
                .getAttribute("userService");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (userService != null &&
                userService.authenticate(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // Show success popup, then open the dashboard.
            response.setContentType("text/html;charset=UTF-8");

            String dashboardUrl =
                response.encodeRedirectURL(
                    request.getContextPath() + "/dashboard"
                );

            response.getWriter().println(
                "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'>" +
                "<title>Login Successful</title></head><body>" +
                "<script>" +
                "alert('Login successful! Welcome back to StudyMate!');" +
                "window.location.href='" + dashboardUrl + "';" +
                "</script>" +
                "<p>Login successful. Opening your dashboard...</p>" +
                "</body></html>"
            );

        } else {

            // Show error popup and return to the login page.
            response.setStatus(
                HttpServletResponse.SC_UNAUTHORIZED
            );
            response.setContentType("text/html;charset=UTF-8");

            String loginUrl =
                response.encodeRedirectURL(
                    request.getContextPath() + "/ui/login.html"
                );

            response.getWriter().println(
                "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'>" +
                "<title>Login Failed</title></head><body>" +
                "<script>" +
                "alert('Invalid username or password. Please try again.');" +
                "window.location.href='" + loginUrl + "';" +
                "</script>" +
                "<p>Login failed. Returning to the login page...</p>" +
                "</body></html>"
            );
        }
    }
}
