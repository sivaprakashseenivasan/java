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
 * Servlet implementation class loginn
 */
@WebServlet("/loginn")
public class loginn extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public loginn() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		String na=request.getParameter("wname");
		System.out.println(na);

		
		String pa=request.getParameter("wpass");
		System.out.println(pa);
		
		
		try
		{
			String query="select * from tabb where Name=? && Password=?";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, na);
			ps.setString(2, pa);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				
				RequestDispatcher rd=request.getRequestDispatcher("welcome.html");
				rd.forward(request, response);
			}
			else
			{
				out.println("<h2 style='color:red;text-align:center>Name/Password is wrong</h2>");
				RequestDispatcher rd=request.getRequestDispatcher("loginn.html");
				rd.include(request, response);
			}
			
			
		}
		catch(Exception hj)
		{
			System.out.println(hj);
		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
