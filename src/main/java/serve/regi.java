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
 * Servlet implementation class regi
 */
@WebServlet("/regi")
public class regi extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public regi() {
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
		
		String ge=request.getParameter("qgen");
		if(ge==null||ge.isEmpty())
		{
			System.out.println("Gender is missing");
		}
		else
		{
			System.out.println(ge);
		}
		
		String nu=request.getParameter("qnum");
		System.out.println(nu);
		
		String mail=request.getParameter("qmail");
		System.out.println("mail");
		
		String dep=request.getParameter("qdept");
		System.out.println("dep");
		
		String add=request.getParameter("qadd");
		System.out.println(add);
		
		String res=request.getParameter("qres");
		System.out.println(res);
		
		try
		{
			String query="insert into `tabb`(`Name`,`Password`,`Gender`,`Number`,`Email`,`Department`,`Address`,`Resume`)values(?,?,?,?,?,?,?,?)";
			
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, na);
			ps.setString(2, pa);
			ps.setString(3, ge);
			ps.setString(4, nu);
			ps.setString(5, mail);
			ps.setString(6, dep);
			ps.setString(7, add);
			ps.setString(8, res);
			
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
