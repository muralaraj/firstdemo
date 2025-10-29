package soft;

import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Firstservlet extends HttpServlet {
	public void doGet(HttpServletRequest req,HttpServletResponse res) {
		 int first = Integer.parseInt(req.getParameter("one"));
		 int second = Integer.parseInt(req.getParameter("two"));
		 int result = first + second;
		 
		 try {
			 PrintWriter pw = res.getWriter();
			 pw.print("Sum of two value is: "+result);
		 }
		 catch(Exception ex) {}
	}
	
	
}







