<%@ page import="java.sql.*"%>

<html>
<head>
<title>User Details</title>
</head>
<body>

	<h2>User Details</h2>

	<%
	try {
		Class.forName("org.postgresql.Driver");
		Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/MockProject","postgres","Hrishi@0710");

		String query = "SELECT * FROM users";
		PreparedStatement pst = conn.prepareStatement(query);
		ResultSet rs = pst.executeQuery();
	%>

	<table border="1" cellpadding="5">
		<tr>
			<th>Name</th>
			<th>Email</th>
			<th>Phone</th>
			<th>Address</th>
			<th>Age</th>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("name")%></td>
			<td><%=rs.getString("email")%></td>
			<td><%=rs.getLong("phone")%></td>
			<td><%=rs.getString("address")%></td>
			<td><%=rs.getInt("age")%></td>
		</tr>


		<%
		}
		} catch (Exception e) {
		System.out.println("Error");
		} 
		%>
		
		
		<a href="adduser.jsp">Add User</a>
	</table>

</body>
</html>
