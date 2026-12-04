package kaushik;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class viewServlet
 */
@WebServlet("/viewServlet")
public class viewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public viewServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		List<emp> list=empDao.getAllEmployee();
		
		out.print("<table border='2' width='100%'>");
		out.print("<tr>"
				+"<th>Id</th>"
				+"<th>Name</th>"
				+"<th>Email</th>"
				+"<th>Gender</th>"
				+"<th>Country</th>"
				+"<th>Edit</th>"
				+"<th>Delete</th>"
				+"</tr>");
		
		for(emp e:list) {
			out.print("<tr>"
					+"<td>"+e.getId()+"</td>"
					+"<td>"+e.getName()+"</td>"
					+"<td>"+e.getEmail()+"</td>"
					+"<td>"+e.getGender()+"</td>"
					+"<td>"+e.getCountry()+"</td>"
					+"<td><a href='EditServlet?id="+e.getId()+"'>edit</a></td>"
					+"<td><a href='deleteServlet?id="+e.getId()+"'>delete</a></td>"
					+"</tr>");		
			
		}
		out.print("</table>");
		out.close();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
