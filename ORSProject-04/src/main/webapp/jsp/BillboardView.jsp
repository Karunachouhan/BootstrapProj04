<%@page import="in.co.rays.proj4.controller.BillboardCtl"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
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
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.BillboardBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update Bill Board" : "Add Bill Board"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.BILL_BOARD_CTL%>" method="post">
			<table>
				<tr>
					<th>Billboard Code<font color="red">*</font></th>
					<td><input type="text" name="billboardCode"
						placeholder="enter your bill board code"
						value="<%=DataUtility.getStringData(bean.getBillBoardCode())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("billboardCode", request)%></td>
				</tr>

				<tr>
					<th>Location<font color="red">*</font></th>
					<td><input type="text" name="location"
						placeholder="enter your location"
						value="<%=DataUtility.getStringData(bean.getLocation())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("location", request)%></td>
				</tr>

				<tr>
					<th>Width<font color="red">*</font></th>
					<td><input type="text" name="width"
						placeholder="enter your width"
						value="<%=DataUtility.getStringData(bean.getWidth())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("width", request)%></td>
				</tr>

				<tr>
					<th>Height<font color="red">*</font></th>
					<td><input type="text" name="height"
						placeholder="enter your height"
						value="<%=DataUtility.getStringData(bean.getHeight())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("height", request)%></td>
				</tr>

				<tr>
					<th>Monthly Rent<font color="red">*</font></th>
					<td><input type="text" name="monthlyRent"
						placeholder="enter your monthly rent"
						value="<%=DataUtility.getStringData(bean.getMonthlyRent())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("monthlyRent", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=BillboardCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>

</body>
</html>