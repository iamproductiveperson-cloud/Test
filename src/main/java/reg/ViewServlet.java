package reg;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import dao.UserDAO;

/**
 * Servlet implementation class ViewServlet
 */
@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		 response.setContentType("text/html");
	        PrintWriter printWriter=response.getWriter();
	        
	        printWriter.println("<a href='users.html'>Add New User</a>");
	        printWriter.println("<h1>Users List</h1>");
	        
	        List<User> list=UserDAO.getAllUsers();
	        
	        printWriter.print("<table border='1' bordercolor='#009879' width='50%'");
	        printWriter.print("<tr><th>Id</th><th>Name</th><th>Email</th><th>Password</th><th>Edit</th><th>Delete</th></tr>");
	        for(User e:list){
	            // each row is identified by means of its id
	            // hence on click of 'edit', it is sent as
	            // <a href='EditServlet?id="+e.getId()+"'>edit</a>
	            // on click of 'delete', it is sent as
	            // <a href='DeleteServlet?id="+e.getId()+"'>delete</a>
	            printWriter.print("<tr><td >"+e.getId()+"</td><td>"+e.getName()+"</td><td>"+e.getEmail()+"</td><td>"+e.getPassword()+"</td><td><a href='EditServlet?id="+e.getId()+"'>edit</a></td><td><a href='DeleteServlet?id="+e.getId()+"'>delete</a></td></tr>");
	        }
	        printWriter.print("</table>");
	        
	        printWriter.close();
		
	}

}
