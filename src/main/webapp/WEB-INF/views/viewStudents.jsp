<%@ page import="java.util.List" %>
<%@ page import="com.cdac.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Students</title>
</head>
<body>

    <h2>Registered Students</h2>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Gender</th>
            <th>Action</th>
        </tr>

        <%
            List<Student> students =
                (List<Student>) request.getAttribute("students");

            if(students != null && !students.isEmpty()) {

                for(Student s : students) {
        %>

        <tr>
            <td><%= s.getSid() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getGender() %></td>

            <td>

                <a href="editStudent?sid=<%= s.getSid() %>">
                    Update
                </a>

                <form action="${pageContext.request.contextPath}/delete"
				      method="post"
				      style="display:inline;"
				      onsubmit="return confirm('Are you sure you want to delete this student?');">
				
				    <input type="hidden"
				           name="id"
				           value="<%= s.getSid() %>">
				
				    <button type="submit">Delete</button>

				</form>

            </td>
        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="6">No Students Found</td>
        </tr>

        <%
            }
        %>

    </table>

    <br>

    <a href="register">Register New Student</a>

</body>
</html>