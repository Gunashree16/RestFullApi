package url;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class secondservlet
 */
@WebServlet(name = "urlsecondservlet", urlPatterns = { "/urlsecondservlet" })
public class secondservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 String username = request.getParameter("username");
	     String password = request.getParameter("password");
	     response.setContentType("text/html");
	     PrintWriter out = response.getWriter();
	     out.println("second servlet");
	     out.println("<a href='urlthirdservlet?username= " + username + " & password = "+password +" ' >Next</a>");
	}

}
