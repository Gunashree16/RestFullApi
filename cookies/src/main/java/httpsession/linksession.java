package httpsession;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class linksession
 */
@WebServlet("/linksession")
public class linksession extends HttpServlet {
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String username = request.getParameter("username");
	        String password = request.getParameter("password");

	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

        out.println("you are in linkcookie page");
        
        out.println("<a href=\"gethttpsession\">Go to content page</a>");
	}

}
