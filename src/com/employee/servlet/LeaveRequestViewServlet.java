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
 * Servlet implementation class LeaveRequestViewServlet
 */
@WebServlet("/LeaveRequestViewServlet")
public class LeaveRequestViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LeaveRequestViewServlet() {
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
		if(session==null || session.getAttribute("admin_id")==null)
		{
			response.getWriter().println("<script>alert('Session expired.Please Login again..!!');</script>");
			return;
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/employee_db",
					"root",
					"system"
					);
			String sql="SELECT l.leave_id,e.name,l.start_date,l.end_date,l.leave_type,l.reason,l.status"
					+ " FROM leave_request l JOIN employee e "
					+ "ON l.emp_id=e.emp_id";
			
			PreparedStatement ps=con.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			response.getWriter().println("Employee Leave Request List");
			response.getWriter().println("<table border=1> ");
			response.getWriter().println("<tr><th>Name</th><th>Start Date</th><th>End Date</th><th>Leave Type</th><th>Reason</th>"
					+ "<th>Status</th><th>Action</th></tr>");
			while(rs.next())
			{
				int leaveId = rs.getInt("leave_id");
				response.getWriter().println("<tr>");
				response.getWriter().println("<td>"+rs.getString("name")+"</td>");
				response.getWriter().println("<td>"+rs.getString("start_date")+"</td>");
				response.getWriter().println("<td>"+rs.getString("end_date")+"</td>");
				response.getWriter().println("<td>"+rs.getString("leave_type")+"</td>");
				response.getWriter().println("<td>"+rs.getString("reason")+"</td>");
				response.getWriter().println("<td>"+rs.getString("status")+"</td>");
				response.getWriter().println(
	                    "<td>" +
	                    "<a href='UpdateLeaveStatusServlet?leaveId=" + leaveId + "&status=Approved'>Approve</a> | " +
	                    "<a href='UpdateLeaveStatusServlet?leaveId=" + leaveId + "&status=Rejected'>Reject</a>" +
	                    "</td>"
	                );

				response.getWriter().println("</tr>");
				
			}
			response.getWriter().println("</table>");
			rs.close();
			ps.close();
			con.close();

		}
		
		catch(Exception e)
		{
			e.printStackTrace();
			response.getWriter().println("Error : "+e.getMessage());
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
