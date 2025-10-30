<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*" %>   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Student form</h1>
<form method="post">
studentId: <input name="studentId" type="text"> <br><br>
name:<input name="name"  type="text"><br><br>
email:<input name="email"  type="text"><br><br>
course:<input name="course" type="text" ><br><br>
yearOfEnrollment:<input name=yearOfEnrollment type="text"><br><br>

<input name="action" type="submit" value="insert"><br><br>
<input name="action" type="submit" value="viewAll"><br><br>
<input name="action" type="submit" value="update"><br><br>
<input name="action" type="submit" value="delete"><br><br>
</form>

</body>
<body>
 

<%
    String studentId = request.getParameter("studentId");
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String course = request.getParameter("course");
    String yearOfEnrollment = request.getParameter("yearOfEnrollment");
    String action = request.getParameter("action");

    if(action != null) {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/machinetext","root","@Kana1137");

            if("insert".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(name,email,course,yearOfEnrollment) VALUES(?,?,?,?)");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);
                ps.setInt(4, Integer.parseInt(yearOfEnrollment));
                int rows = ps.executeUpdate();
                if(rows>0) {
                    out.println("<p style='color:green;'>Student inserted successfully!</p>");
                } else {
                    out.println("<p style='color:red;'>Insert failed!</p>");
                }
                ps.close();

            } else if("viewAll".equals(action)) {
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM student");
                out.println("<h3>All student</h3><ul>");
                while(rs.next()) {
                    out.println("<li>ID: "+ rs.getInt("studentId") 
                        + ", name: " + rs.getString("name") 
                        + ", email: " + rs.getString("email") 
                        + ", course: " + rs.getString("course") 
                        + ", yearOfEnrollment: " + rs.getInt("yearOfEnrollment") + "</li>");
                }
                out.println("</ul>");
                rs.close();
                stmt.close();

            } else if("update".equals(action)) {
                if(studentId==null || studentId.isEmpty()) {
                    out.println("<p style='color:red;'>ID required for update!</p>");
                } else {
                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE student SET name=?, email=?, course=?, yearOfEnrollment=? WHERE studentId=?");
                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, course);
                    ps.setInt(4, Integer.parseInt(yearOfEnrollment));
                    ps.setInt(5, Integer.parseInt(studentId));
                    int rows = ps.executeUpdate();
                    if(rows>0) {
                        out.println("<p style='color:green;'>student updated successfully!</p>");
                    } else {
                        out.println("<p style='color:red;'>Update failed! ID not found.</p>");
                    }
                    ps.close();
                }

            } else if("delete".equals(action)) {
                if(studentId==null || studentId.isEmpty()) {
                    out.println("<p style='color:red;'>ID required for delete!</p>");
                } else {
                    PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE studentId=?");
                    ps.setInt(1, Integer.parseInt(studentId));
                    int rows = ps.executeUpdate();
                    if(rows>0) {
                        out.println("<p style='color:green;'>student deleted successfully!</p>");
                    } else {
                        out.println("<p style='color:red;'>Delete failed! ID not found.</p>");
                    }
                    ps.close();
                }
            }

        } catch(Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        } 
    }
%>
</body>
</html>