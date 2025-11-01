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
 * Servlet implementation class regiii
 */
@WebServlet("/regiii")
public class regiii extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public regiii() {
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
		
		String na=request.getParameter("qname");
		System.out.println(na);
		
		String pa=request.getParameter("qpass");
		System.out.println(pa);
		
		String nu=request.getParameter("qnum");
		System.out.println(nu);
		
		String mail=request.getParameter("qmail");
		System.out.println("mail");
		try
		{
			String query="insert into `stabb`(`Name`,`Password`,`Number`,`Email`)values(?,?,?,?)";
			
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, na);
			ps.setString(2, pa);
			ps.setString(3, nu);
			ps.setString(4, mail);
			
			if(ps.executeUpdate()>0)
			{
				RequestDispatcher rd=request.getRequestDispatcher("regi.html");
				rd.include(request, response);
				out.println("<h2 style='colour:blue';'text-align:center'>Registerd successfully</h2>");
			}
			
		}
		catch(Exception qw)
		{
			System.out.println(qw);
		}		
	}



	}

}
