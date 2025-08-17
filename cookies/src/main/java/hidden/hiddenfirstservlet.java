package hidden;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;



@WebServlet("/hiddenfirstservlet")
public class hiddenfirstservlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{    
    	  response.setContentType("text/html");
    	  String password = request.getParameter("password");
    	  String username = request.getParameter("username");
 		  PrintWriter out = response.getWriter();
 		  out.println("<form action='secondservlet' method ='post'>");
          out.println("<input type='hidden' name='username' value='" + username + "'/>");
          out.println("<input type='hidden' name='password' value='" + password + "'/>");
          out.println("<button type='submit'>Go to Page 2</button>");
          out.println("</form>");
		 
	
	}

}
