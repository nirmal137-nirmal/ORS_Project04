<%@page import="in.co.rays.proj4.model.RoleModel"%>
<%@page import="in.co.rays.proj4.bean.RoleBean"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="in.co.rays.proj4.controller.UserCtl"%>
<%@page import="in.co.rays.proj4.controller.UserListCtl"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.BaseCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.bean.UserBean"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>

<body>
	<jsp:useBean id="gbean" class="in.co.rays.proj4.bean.UserBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);

	List<UserBean> nextList = (List<UserBean>) request.getAttribute("nextList");

	List<UserBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);

	int index = (pageNo - 1) * pageSize + 1;

	Iterator<UserBean> it = list.iterator();

	HashMap<String, String> map = new HashMap<String, String>();
	map.put("Male", "Male");
	map.put("Female", "Female");
	map.put("Other", "Other");

	/* For add column Role Name */
	RoleBean rbean = new RoleBean();
	RoleModel rmodel = new RoleModel();

	List<RoleBean> roleList = (List) request.getAttribute("roleList");
	%>

	<%@ include file="Header.jsp"%>


	<div align="center">

		<h1>User List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.USER_LIST_CTL%>" method="post">

			<table>
				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="search by firstName"></td>
					<th>Last Name</th>
					<td><input type="text" name="lastName" value=""
						placeholder="search by lastName"></td>
					<th>Email</th>
					<td><input type="email" name="login" value=""
						placeholder="search by email"></td>

					<th>Role</th>
					<td><%=HTMLUtility.getList("roleId", DataUtility.getStringData(gbean.getRoleId()), roleList)%></td>


					<th>Gender</th>
					<td><%=HTMLUtility.getList("gender", DataUtility.getStringData(gbean.getGender()), map)%></td>
					<td><input type="submit" name="operation"
						value="<%=UserCtl.OP_SEARCH%>"></td>

				</tr>
			</table>


			<table border="1" width="100%">

				<tr style="background-color: #6FA7A0;">

					<!-- Java Script ka event use kara hai  -->
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<!-- <th>Id</th> -->
					<th>Profile</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Login</th>
					<th>DOB</th>
					<!-- <th>Role ID</th> -->
					<th>Role Name</th>
					<th>Gender</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {

					UserBean bean = it.next();

					rbean = rmodel.findByPk(bean.getRoleId());
				%>

				<tr align="center" style="background-color: rgb(192, 192, 192);">

					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>

					<td><%=index++%></td>
					<%-- <td><%=bean.getId()%></td> --%>
					<td><img
						src="<%=ORSView.UPLOAD_PHOTO_CTL + "?id=" + bean.getId()%>"
						width="60" height="60"
						style="object-fit: cover; border-radius: 50%; border: 1px solid #ccc;"></td>
					<%-- <th><%=rbean.get%></th> --%>
					<td><%=bean.getFirstName()%></td>
					<td><%=bean.getLastName()%></td>
					<td><%=bean.getLogin()%></td>
					<td><%=bean.getDob()%></td>
					<%-- <td><%=bean.getRoleId() %></td> --%>
					<td><%=rbean.getName()%></td>
					<td><%=bean.getGender()%></td>

					<td><a href="<%=ORSView.USER_CTL + "?id=" + bean.getId()%>">Edit</a></td>

				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">

				<input type="hidden" name="pageNo" value="<%=pageNo%>">

				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%>
						value="<%=BaseCtl.OP_PREVIOUS%>"></td>
					<td align="center"><input type="submit" name="operation"
						value="<%=BaseCtl.OP_DELETE%>"></td>
					<td align="right"><input type="submit" name="operation"
						<%=nextList.size() == 0 ? "disabled" : ""%>
						value="<%=UserListCtl.OP_NEXT%>"></td>
				</tr>
			</table>


		</form>

	</div>
	<%-- <div align="center">
		<!-- View pe page No or Page Size Dikhane ke liye  -->
		<h2><%="pageNo = " + pageNo + "|" + "pageSize = " + list.size()%></h2>

	</div> --%>

	<%@ include file="Footer.jsp"%>

</body>
</html>