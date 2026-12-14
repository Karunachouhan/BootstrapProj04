<%@page import="in.co.rays.proj4.controller.VendingMachineCtl"%>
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
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.VendingMachineBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update Vending Machine" : "Add Vending Machine"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.VENDING_MACHINE_CTL%>" method="post">
			<table>
				<tr>
					<th>Machine Code<font color="red">*</font></th>
					<td><input type="text" name="machineCode"
						placeholder="enter your machine code"
						value="<%=DataUtility.getStringData(bean.getMachineCode())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("machineCode", request)%></td>
				</tr>

				<tr>
					<th>Machine Location<font color="red">*</font></th>
					<td><input type="text" name="machineLocation"
						placeholder="enter your machine location"
						value="<%=DataUtility.getStringData(bean.getMachineLocation())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("machineLocation", request)%></td>
				</tr>

				<tr>
					<th>Total Slots<font color="red">*</font></th>
					<td><input type="number" name="totalSlots"
						placeholder="enter your total slots"
						value="<%=DataUtility.getStringData(bean.getTotalSlots())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("totalSlots", request)%></td>
				</tr>

				<tr>
					<th>Available Products<font color="red">*</font></th>
					<td><input type="number" name="availableProducts"
						placeholder="enter your available products"
						value="<%=DataUtility.getStringData(bean.getAvailableProducts())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("availableProducts", request)%></td>
				</tr>

				<tr>
					<th>Machine Status<font color="red">*</font></th>
					<td><input type="text" name="machineStatus"
						placeholder="enter your machine status"
						value="<%=DataUtility.getStringData(bean.getMachineStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("machineStatus", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=VendingMachineCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>