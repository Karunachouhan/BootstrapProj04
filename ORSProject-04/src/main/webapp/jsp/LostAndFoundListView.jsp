<%@page import="in.co.rays.proj4.bean.LostAndFoundBean"%>
<%@page import="in.co.rays.proj4.controller.FacultyCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.FacultyBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<LostAndFoundBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<LostAndFoundBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Lost And Found List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		
		<form action="<%=ORSView.LOST_AND_FOUND_LIST_CTL%>" method="post">
			<table border="10px" width="100%">
				<tr style="background: skyblue">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Item Name</th>
					<th>Item Color</th>
					<th>Lost Date</th>
					<th>Lost Location</th>
					<th>Contact Number</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					LostAndFoundBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getItemName()%></td>
					<td><%=bean.getItemColor()%></td>
					<td><%=bean.getLostDate()%></td>
					<td><%=bean.getLostLocation()%></td>
					<td><%=bean.getContactNumber()%></td>
					<td><a href="<%=ORSView.LOST_AND_FOUND_CTL + "?id=" + bean.getId()%>">Edit</a>
				</tr>
				<%
				}
				%>

			</table>
			<%@include file="ListFooter.jsp"%>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>