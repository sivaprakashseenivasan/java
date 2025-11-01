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
 * Servlet implementation class update
 */
@WebServlet("/update")
public class update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update() {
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
		
		String idd=request.getParameter("wid");
		String na=request.getParameter("qname");
		String pa=request.getParameter("qpass");
		String ge=request.getParameter("qgen");
		String nu=request.getParameter("qnum");
		String mail=request.getParameter("qmail");
		String dep=request.getParameter("qdept");
		String add=request.getParameter("qadd");
		String res=request.getParameter("qres");
		
		try
		{
			String query="UPDATE tabb SET Name=?,Password=?,Gender=?,Number=?,Email=?,Department=?,Address=?,Resume=? WHERE id=?";
			
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, na);
			ps.setString(2, pa);
			ps.setString(3, ge);
			ps.setString(4, nu);
			ps.setString(5, mail);
			ps.setString(6, dep);
			ps.setString(7, add);
			ps.setString(8, res);
			ps.setString(9, idd);
			
			int updatedrow=ps.executeUpdate();
			if(updatedrow>0)
			{
				RequestDispatcher rd=request.getRequestDispatcher("menu.html");
				rd.include(request, response);
				out.println("UPDATED SUCESSFULLY");
			}
			
		}
		catch(Exception kl)
		{
			kl.printStackTrace();
			out.println(kl);
		}
		
		
		
	}

}
