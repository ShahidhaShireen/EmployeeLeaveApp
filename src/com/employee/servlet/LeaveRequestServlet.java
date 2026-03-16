package com.employee.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LeaveRequestServlet
 */
@WebServlet("/LeaveRequestServlet")
public class LeaveRequestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LeaveRequestServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("emp_id")==null)
		{
			response.getWriter().println("<script>alert('Session expired.Please Login again..!!');</script>");
			return;
		}
		
		int emp_id=(int)session.getAttribute("emp_id");
		String leaveType=request.getParameter("leave_type");
		String start=request.getParameter("start_date");
		String end=request.getParameter("end_date");
		String reason=request.getParameter("reason");
		response.setContentType("text/html");
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/employee_db",
					"root",
					"system"
					);
			String sql="INSERT INTO leave_request(emp_id,leave_type,start_date,end_date,reason)values(?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1,emp_id);
			ps.setString(2, leaveType);
			ps.setString(3,start);
			ps.setString(4, end);
			ps.setString(5, reason);
			ps.executeUpdate();
			
			response.getWriter().println(
				    "<script>" +
				    "alert('Request submitted successfully');" +
				    "window.location='EmployeeCheckStatus.html';" +
				    "</script>");
			ps.close();
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			response.getWriter().println("Error : "+e.getMessage());
		}
		doGet(request, response);
	}

}
