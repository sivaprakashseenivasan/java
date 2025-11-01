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

/**
 * Servlet implementation class sportregister
 */
@WebServlet("/sportregister")
public class sportregister extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public sportregister() {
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
		
		String name=request.getParameter("rname");
		System.out.println(name);
		
		String number=request.getParameter("rphone");
		System.out.println(number);
		
		String password=request.getParameter("rpass");
		System.out.println(password);
		
		String mail=request.getParameter("rmail");
		System.out.println(mail);
		
		try 
		{
			String query="insert into `registersport`(`name`,`number`,`password`,`email`)values(?,?,?,?)";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, number);
			ps.setString(3, password);
			ps.setString(4, mail);
			
			if(ps.executeUpdate()>0)
			{
				RequestDispatcher rd=request.getRequestDispatcher("homemenu.html");
				rd.include(request, response);
				out.println("register successfully");								
			}
		}
		catch(Exception qw)
		{
			System.out.println(qw);
		}

	}

}
