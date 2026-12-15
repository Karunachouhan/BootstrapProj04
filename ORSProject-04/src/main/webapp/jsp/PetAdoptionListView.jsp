<%@page import="in.co.rays.proj4.bean.PetAdoptionBean"%>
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
    <title>Pet Adoption List</title>

    <style>
        table th,
        table td {
            text-align: center;
            vertical-align: middle;
        }
    </style>
</head>
<body>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<PetAdoptionBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<PetAdoptionBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Pet Adoption List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		
		<form action="<%=ORSView.PET_ADOPTION_LIST_CTL%>" method="post">
			<table border="10px" width="100%">
				<tr style="background: skyblue">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Pet Name</th>
					<th>Pet Type</th>
					<th>Breed</th>
					<th>Age</th>
					<th>Adoption Status</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					PetAdoptionBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getPetName()%></td>
					<td><%=bean.getPetType()%></td>
					<td><%=bean.getBreed()%></td>
					<td><%=bean.getAge()%></td>
					<td><%=bean.getAdoptionStatus()%></td>
					<td><a href="<%=ORSView.PET_ADOPTION_CTL + "?id=" + bean.getId()%>">Edit</a>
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