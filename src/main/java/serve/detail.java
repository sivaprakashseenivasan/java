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
 * Servlet implementation class detail
 */
@WebServlet("/detail")
public class detail extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public detail() {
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
		
		String p=request.getParameter("zid");
		out.println(p);
		
		if(p.equals(p))
		{
			try
			{
				String query="select * from tabb where id=?";
				PreparedStatement ps=mysql.getConnection().prepareStatement(query);
				ps.setString(1, p);
				
				ResultSet rs=ps.executeQuery();
				if(rs.next())
				{
					String a=rs.getString(2);
					String b=rs.getString(3);
					String c=rs.getString(4);
					String d=rs.getString(5);
					String e=rs.getString(6);
					String f=rs.getString(7);
					String g=rs.getString(8);
					String h=rs.getString(9);
					
					RequestDispatcher rd=request.getRequestDispatcher("menu.html");
					rd.include(request, response);
					out.println("<form>\r\n"
							+ "<table border=\"5\";height=\"10\"; text-align=\"center\">\r\n"
							+ "<tr>\r\n"
							+ "<th>Name</th>\r\n"
							+ "<th>Password</th>\r\n"
							+ "<th>Gender</th>\r\n"
							+ "<th>Number</th>\r\n"
							+ "<th>Email</th>\r\n"
							+ "<th>Department</th>\r\n"
							+ "<th>Address</th>\r\n"
							+ "<th>Resume</th>\r\n"
							+ "</tr>\r\n"
							+ "\r\n"
							+ "<tr>\r\n"
							+ "<td>"+a+"</td>\r\n"
							+ "<td>"+b+"</td>\r\n"
							+ "<td>"+c+"</td>\r\n"
							+ "<td>"+d+"</td>\r\n"
							+ "<td>"+e+"</td>\r\n"
							+ "<td>"+f+"</td>\r\n"
							+ "<td>"+g+"</td>\r\n"
							+ "<td>"+h+"</td>\r\n"
							+ "</tr>\r\n"
							+ "</table>\r\n"
							+ "</form>\r\n"
							+ "");
				}
				else
				{
					RequestDispatcher rd=request.getRequestDispatcher("menu.html");
					rd.include(request, response);
					out.println("No record found");

					
				}
			}
			catch(Exception we)
			{
				we.printStackTrace();
				out.println(we);
			}
		}
		else
		{
			
		}
		
	}

}
