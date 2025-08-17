import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/content")
public class content extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public content() {
        super();
    }

    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

    
        Cookie userCookie = new Cookie("username", username);
        Cookie passCookie = new Cookie("password", password);
        response.addCookie(userCookie);
        response.addCookie(passCookie);

        // Redirect to same servlet to trigger cookie read
        response.sendRedirect("cookies");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Cookie[] cookies = request.getCookies();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h3>Username: " + cookies[0].getValue() + "</h3>");
        out.println("<h3>Password: " + cookies[1].getValue() + "</h3>");
    }
}
