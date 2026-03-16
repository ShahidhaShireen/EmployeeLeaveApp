package com.employee.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class CheckStatusServlet
 */
@WebServlet("/CheckStatusServlet")
public class CheckStatusServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CheckStatusServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("emp_id")==null)
		{
			response.getWriter().println("<script>alert('Session expired.Please Login again..!!');</script>");
			return;
		}
		int emp_id=(int)session.getAttribute("emp_id");
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/employee_db",
					"root",
					"system"
					);
			String sql="SELECT leave_type,start_date,end_date,reason,status FROM leave_request WHERE emp_id=?";
			PreparedStatement ps=con.prepareStatement(sql);
			
			
			ps.setInt(1, emp_id);
			ResultSet rs=ps.executeQuery();
			response.getWriter().println("<table border=1>");
			response.getWriter().println("<tr><th>Leave Type</th><th>Start Date</th><th>End Date</th><th>Reason</th><th>Status</th></tr>");
			
			boolean found=false;
			while(rs.next())
			{
				found=true;
				response.getWriter().println("<tr>");
				response.getWriter().println("<td>"+rs.getString("leave_type")+"</td>");
				response.getWriter().println("<td>"+rs.getString("start_date")+"</td>");
				response.getWriter().println("<td>"+rs.getString("end_date")+"</td>");
				response.getWriter().println("<td>"+rs.getString("reason")+"</td>");
				response.getWriter().println("<td>"+rs.getString("status")+"</td>");
				response.getWriter().println("</tr>");

			}
			if(!found)
			{
				response.getWriter().println("<tr> <td colspan='5'><h2>No Leave Request is Found</h2></td></tr>");

			}
			response.getWriter().println("</table>");
			response.getWriter().println("<a href='LogoutServlet'>Logout</a>");
			rs.close();
			ps.close();
			con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			response.getWriter().println("Error :"+e.getMessage());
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
