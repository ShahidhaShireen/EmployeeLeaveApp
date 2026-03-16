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
 * Servlet implementation class CheckOutServlet
 */
@WebServlet("/CheckOutServlet")
public class CheckOutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CheckOutServlet() {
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
			 String sql = "UPDATE attendance SET check_out = CURTIME() " +
                     "WHERE emp_id = ? AND attendance_date = CURDATE()";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, emp_id);
        ps.executeUpdate();

        response.getWriter().println(
            "<script>alert('Check-out successful'); window.location='Attendance.html';</script>"
        );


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
