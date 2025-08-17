package httpsession;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class gethttpsession
 */
@WebServlet("/gethttpsession")
public class gethttpsession extends HttpServlet {
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		 //String username = request.getParameter("username");
		 
	       PrintWriter out = response.getWriter();

	       HttpSession session = request.getSession(false);
	       String username =(String) session.getAttribute("username");
	       out.println("username");
	       
	      
	       
	}

}
