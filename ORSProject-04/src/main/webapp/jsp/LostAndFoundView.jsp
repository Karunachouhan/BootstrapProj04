<%@page import="in.co.rays.proj4.controller.LostAndFoundCtl"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="in.co.rays.proj4.bean.FacultyBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.FacultyCtl"%>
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
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.LostAndFoundBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update LostAndFound" : "Add LostAndFound"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.LOST_AND_FOUND_CTL%>" method="post">
			<table>
				<tr>
					<th>Item Name<font color="red">*</font></th>
					<td><input type="text" name="itemName"
						placeholder="enter your item name"
						value="<%=DataUtility.getStringData(bean.getItemName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itemName", request)%></td>
				</tr>

				<tr>
					<th>Item Color<font color="red">*</font></th>
					<td><input type="text" name="itemColor"
						placeholder="enter your item color"
						value="<%=DataUtility.getStringData(bean.getItemColor())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itemColor", request)%></td>
				</tr>

				<tr>
					<th>Lost Location<font color="red">*</font></th>
					<td><input type="text" name="lostLocation"
						placeholder="enter your lost location"
						value="<%=DataUtility.getStringData(bean.getLostLocation())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostLocation", request)%></td>
				</tr>

				<tr>
					<th>Lost Date<font color="red">*</font></th>
					<td><input type="date" name="lostDate"
						placeholder="enter your lost date"
						value="<%=DataUtility.getStringData(bean.getLostDate())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostDate", request)%></td>
				</tr>

				<tr>
					<th>Contact Number<font color="red">*</font></th>
					<td><input type="text" name="contactNumber"
						placeholder="enter your contact number"
						value="<%=DataUtility.getStringData(bean.getContactNumber())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("contactNumber", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>
                  
                  <tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=LostAndFoundCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>