package reg;


import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import dao.UserDAO;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/user")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		int id1 =  Integer.parseInt(request.getParameter("id"));
		String name =  request.getParameter("n1");
		String email =  request.getParameter("email");
		String password =  request.getParameter("pass");
		
		PrintWriter out = response.getWriter();
		
		User u1= new User();
		u1.setId(id1);
		u1.setName(name);
		u1.setEmail(email);
		u1.setPassword(password);
		
		   int status = UserDAO.save(u1);
	        if (status > 0) {
	            out.print("<p>Record saved successfully!</p>");
	            request.getRequestDispatcher("users.html")
	                .include(request, response);
	        }
	        else {
	            out.println("Sorry! unable to save record");
	        }

	        out.close();
	        
	}

}
