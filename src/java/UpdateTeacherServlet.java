import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/UpdateTeacherServlet")
public class UpdateTeacherServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int tid = Integer.parseInt(request.getParameter("tid"));
        String tname = request.getParameter("tname");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ncit",
                "root",
                ""
            );

            String sql = "UPDATE ncit_teacher SET TeacherName=? WHERE TeacherID=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, tname);
            ps.setInt(2, tid);

            int result = ps.executeUpdate();

            if (result > 0)
                out.println("<h2>Teacher Name Updated Successfully</h2>");
            else
                out.println("<h2>Teacher ID Not Found</h2>");

            con.close();
        }
        catch (Exception e)
        {
            out.println(e);
        }
    }
}
