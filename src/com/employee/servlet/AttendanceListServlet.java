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
 * Servlet implementation class AttendanceListServlet
 */
@WebServlet("/AttendanceListServlet")
public class AttendanceListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AttendanceListServlet() {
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
			String sql="SELECT attendance_date, check_in, check_out " +
                    "FROM attendance WHERE emp_id=? ORDER BY attendance_date DESC";

			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, emp_id);
			ResultSet rs = ps.executeQuery();

            response.getWriter().println("<h2>My Attendance</h2>");
            response.getWriter().println("<table border=1>");
            response.getWriter().println("<tr><th>Date</th><th>Check-In</th><th>Check-Out</th><th>Status</th></tr>");

            while (rs.next()) {
                response.getWriter().println("<tr>");
                response.getWriter().println("<td>" + rs.getDate("attendance_date") + "</td>");
                response.getWriter().println("<td>" + rs.getTime("check_in") + "</td>");
                response.getWriter().println("<td>" + rs.getTime("check_out") + "</td>");
                response.getWriter().println("<td>Present</td>");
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
