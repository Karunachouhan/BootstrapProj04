<%@page import="in.co.rays.proj4.controller.RepairRequestCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.RepairRequestBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update Repair Request" : "Add Repair Request"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.REPAIR_REQUEST_CTL%>" method="post">
			<table>
				<tr>
					<th>Device Name<font color="red">*</font></th>
					<td><input type="text" name="deviceName"
						value="<%=DataUtility.getStringData(bean.getDeviceName())%>"
						placeholder="enter your device name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("deviceName", request)%>
					</td>
				</tr>

				<tr>
					<th>Device Brand<font color="red">*</font></th>
					<td><input type="text" name="deviceBrand"
						value="<%=DataUtility.getStringData(bean.getDeviceBrand())%>"
						placeholder="enter your device brand"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("deviceBrand", request)%></td>
				</tr>

				<tr>
					<th>Problem Description<font color="red">*</font></th>
					<td><input type="text" name="problemDescription"
						value="<%=DataUtility.getStringData(bean.getProblemDescription())%>"
						placeholder="enter your problem description"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("problemDescription", request)%></td>
				</tr>

				<tr>
					<th>Repair Cost<font color="red">*</font></th>
					<td><input type="number" name="repairCost"
						value="<%=DataUtility.getStringData(bean.getRepairCost())%>"
						placeholder="enter your repair cost"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("repairCost", request)%></td>
				</tr>

				<tr>
					<th>Repair Status<font color="red">*</font></th>
					<td><input type="text" name="repairStatus"
						value="<%=DataUtility.getStringData(bean.getRepairStatus())%>"
						placeholder="enter your repair status"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("repairStatus", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=RepairRequestCtl.OP_SAVE%>"></td>

				</tr>

			</table>
		</form>

	</div>
	<%@include file="Footer.jsp"%>

</body>
</html>