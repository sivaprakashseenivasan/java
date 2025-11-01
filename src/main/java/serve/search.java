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
 * Servlet implementation class search
 */
@WebServlet("/search")
public class search extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public search() {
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
		
		String x=request.getParameter("zid");
		System.out.println("searching for ID :"+x);
		try
		{
			String query="select * from tabb where id=?";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, x);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				String a1=rs.getString(2);
				String a2=rs.getString(3);
				String a3=rs.getString(4);
				String a4=rs.getString(5);
				String a5=rs.getString(6);
				String a6=rs.getString(7);
				String a7=rs.getString(8);
				String a8=rs.getString(9);
				
				RequestDispatcher rd=request.getRequestDispatcher("menu.html");
				rd.include(request, response);
				out.println("<form action=\"update\" method=\"post\">\r\n"
						+ "<input type=\"hidden\" id=\"wid\" name=\"wid\" value=\""+x+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=\"qname\">Name :</label>\r\n"
						+ "<input type=\"text\" id=\"qname\" name=\"qname\" value=\""+a1+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=qpass>Password :</label>\r\n"
						+ "<input type=\"Password\" id=qpass name=\"qpass\" value=\""+a2+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=\"qgen\">Gender :</label>\r\n"
						+ "<input type=\"radio\" id=\"qgen\" name=\"qgen\" value=\"Male\""+(a3.equals("Male")?"checked":"")+">Male\r\n"
						+ "<input type=\"radio\" id=\"qgen\" name=\"qgen\" value=\"Female\""+(a3.equals("Female")?"checked":"")+">Female<br>\r\n"
						+ "\r\n"
						+ "<label for=\"qnum\">Number:</label>\r\n"
						+ "<input type=\"text\" id=\"qnum\" name=\"qnum\" value=\""+a4+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=\"qmail\">Mail :</label>\r\n"
						+ "<input type=\"text\" id=\"qmail\" name=\"qmail\" value=\""+a5+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=\"qdept\">Department :</label>\r\n"
						+ "<select id=\"qdept\" name=\"qdept\" >\r\n"
						+ "<option value=\"BSC\""+(a6.equals("BSC")?"selected":"")+">BSC</option>\r\n"
						+ "<option value=\"BCA\""+(a6.equals("BCA")?"selected":"")+">BCA</option>\r\n"
						+ "<option value=\"MEDICAL\""+(a6.equals("MEDICAL")?"selected":"")+">MEDICAL</option>\r\n"
						+ "<option value=\"MECH\""+(a6.equals("MECH")?"selected":"")+">MECH</option>\r\n"
						+ "<option value=\"CIVIL\""+(a6.equals("CIVIL")?"selected":"")+">CIVIL</option>\r\n"
						+ "<option value=\"BE\""+(a6.equals("BE")?"selected":"")+">BE</option>\r\n"
						+ "<option value=\"B.TECH\""+(a6.equals("B.TECH")?"selected":"")+">B.TECH</option>\r\n"
						+ "<option value=\"BOTANY\""+(a6.equals("BOTANY")?"selected":"")+">BOTANY</option>\r\n"
						+ "</select><br>\r\n"
						+ "\r\n"
						
						
						+ "<label for=\"qadd\">Address :</label>\r\n"
						+ "<input type=\"text\" id=\"qadd\" name=\"qadd\" value=\""+a7+"\"><br>\r\n"
						+ "\r\n"
						+ "<label for=\"qres\">Resume</label>\r\n"
						+ "<input type=\"file\" id=\"qres\" name=\"qres\" value=\""+a8+"\"><br>\r\n"
						+ "\r\n"
						+ "<input type=\"submit\" value=\"UPDATE\">\r\n"
						+ "\r\n"
						+ "\r\n"
						+ "\r\n"
						+ "</form>");
				
			}
			else
			{
				RequestDispatcher rd=request.getRequestDispatcher("menu.html");
				rd.include(request, response);
				out.println("No matching items");
			}
		}
		catch(Exception fg)
		{
			fg.printStackTrace();
			out.println(fg);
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
