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
 * Servlet implementation class cricplayer
 */
@WebServlet("/cricplayer")
public class cricplayer extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public cricplayer() {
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
		
		String pla3=request.getParameter("pl3");
		System.out.println(pla3);
		
		String pla4=request.getParameter("pl4");
		System.out.println(pla4);
		
		String pla5=request.getParameter("pl5");
		System.out.println(pla5);
		
		String pla6=request.getParameter("pl6");
		System.out.println(pla6);
		
		String pla7=request.getParameter("pl7");
		System.out.println(pla7);
		
		String pla8=request.getParameter("pl8");
		System.out.println(pla8);
		
		String pla9=request.getParameter("pl9");
		System.out.println(pla9);
		
		String pla10=request.getParameter("pl10");
		System.out.println(pla10);
		
		String pla11=request.getParameter("pl11");
		System.out.println(pla11);
		
		try 
		{
			String query="insert into `crickplayer`(`player1`,`player2`,`player3`,`player4`,`player5`,`player6`,`player7`,`player8`,`player9`,`player10`,`player11`)values(?,?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement ps=mysql.getConnection().prepareStatement(query);
			ps.setString(1, pla1);
			ps.setString(2, pla2);
			ps.setString(3, pla3);
			ps.setString(4, pla4);
			ps.setString(5, pla5);
			ps.setString(6, pla6);
			ps.setString(7, pla7);
			ps.setString(8, pla8);
			ps.setString(9, pla9);
			ps.setString(10, pla10);
			ps.setString(11, pla11);
			
			if(ps.executeUpdate()>0)
			{
				try {
		            String query1 = "SELECT player1, player2, player3, player4, player5, player6, player7, player8, player9, player10, player11 FROM crickplayer ORDER BY id DESC LIMIT 1";
		            PreparedStatement pss = mysql.getConnection().prepareStatement(query1);
		            ResultSet rs = pss.executeQuery();

		            RequestDispatcher rdd = request.getRequestDispatcher("cricketmember.html");
		            rdd.include(request, response);

		            out.println("<form>");
		            out.println("<table border='2' style='width: 60%; text-align: center;margin: auto;margin-top:30px; padding: 20px;'>");
		            out.println("<tr style='padding:5px;font-family: \\\"Tektur\\\", sans-serif; color:red'><th>S.NO</th><th >CRICKET PLAYER NAMES</th></tr>");
		            out.println("<th style='padding:5px;'>");

		            int count = 1;
		            if (rs.next())
		            {
		                String player1 = rs.getString("player1");
		                String player2 = rs.getString("player2");
		                String player3 = rs.getString("player3");
		                String player4 = rs.getString("player4");
		                String player5 = rs.getString("player5");
		                String player6 = rs.getString("player6");
		                String player7 = rs.getString("player7");
		                String player8 = rs.getString("player8");
		                String player9 = rs.getString("player9");
		                String player10 = rs.getString("player10");
		                String player11 = rs.getString("player11");
		                

		                out.println("<tr><td>" + count++ + "</td><td>" + player1 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player2 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player3 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player4 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player5 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player6 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player7 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player8 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player9 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player10 + "</td></tr>");
		                out.println("<tr><td>" + count++ + "</td><td>" + player11 + "</td></tr>");
		            } 
		            else
		            {
		                out.println("<tr><td colspan='11'>No players found</td></tr>");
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
