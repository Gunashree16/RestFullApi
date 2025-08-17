package hidden;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Thirdservlet")
public class Thirdservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");
  	     String password = request.getParameter("password");
  	     String username = request.getParameter("username");
		 try(PrintWriter out = response.getWriter())
		 {
			 out.println("<p>Username: " + username + "</p>");
             out.println("<p>Password: " + password + "</p>");
		

	}

}
}