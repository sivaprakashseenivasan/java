package serve;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class loginsport
 */
@WebServlet("/loginsport")
public class loginsport extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public loginsport() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		String na=request.getParameter("lname");
		System.out.println(na);
		
		String pass=request.getParameter("lpass");
		System.out.println(pass);
		
		try
		{		
			String query="select * from registersport where name=? && password=?";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			
			ps.setString(1, na);
			ps.setString(2, pass);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				RequestDispatcher rd=request.getRequestDispatcher("homesub.html");
				rd.include(request, response);
			}
			else {
				
				RequestDispatcher rd=request.getRequestDispatcher("homemenu.html");
				out.println("Username or password wrong");
				rd.include(request, response);
			}
			
			
		}
		catch(Exception qw)
		{
			
		}
	}

}
