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
 * Servlet implementation class carromplayer
 */
@WebServlet("/carromplayer")
public class carromplayer extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public carromplayer() {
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
		
		String pla1=request.getParameter("pl1");
		System.out.println(pla1);
		
		String pla2=request.getParameter("pl2");
		System.out.println(pla2);
		
		try 
		{
			String query="insert into `carromplayer`(`player1`,`player2`)values(?,?)";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			 ps.setString(1, pla1);
	          ps.setString(2, pla2);
			
			if(ps.executeUpdate()>0)
			{

			        try {
			            String query1 = "SELECT player1, player2 FROM carromplayer ORDER BY id DESC LIMIT 1";
			            PreparedStatement pss = mysql.getConnection().prepareStatement(query1);
			            ResultSet rs = pss.executeQuery();

			            RequestDispatcher rdd = request.getRequestDispatcher("carrommember.html");
			            rdd.include(request, response);

			            out.println("<form>");
			            out.println("<table border='2' style='width: 60%; text-align: center;margin: auto;margin-top:30px; padding: 20px;'>");
			            out.println("<tr style='padding:5px;font-family: \\\"Tektur\\\", sans-serif; color:red'><th>S.NO</th><th >CARROM PLAYER NAMES</th></tr>");
			            out.println("<th style='padding:5px;'>");
			            

			            int count = 1;
			            if (rs.next())
			            {
			                String player1 = rs.getString("player1");
			                String player2 = rs.getString("player2");

			                out.println("<tr><td>" + count++ + "</td><td>" + player1 + "</td></tr>");
			                out.println("<tr><td>" + count++ + "</td><td>" + player2 + "</td></tr>");
			            } 
			            else
			            {
			                out.println("<tr><td colspan='2'>No players found</td></tr>");
			            }

			            out.println("</table>");
			            out.println("</form>");
			            rs.close();
			            ps.close();

			        }
			        catch (Exception e) 
			        {
			            e.printStackTrace();
			            out.println("<p>Error: " + e.getMessage() + "</p>");
			        }							
			}
		}

		
		catch(Exception qw)
		{
			System.out.println(qw);
		}
		
	}

}
