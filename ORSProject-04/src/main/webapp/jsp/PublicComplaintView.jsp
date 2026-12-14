<%@page import="in.co.rays.proj4.controller.PublicComplaintCtl"%>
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
<jsp:useBean id="bean" class="in.co.rays.proj4.bean.PublicComplaintBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update Public Complaint" : "Add Public Complaint"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.PUBLIC_COMPLAINT_CTL%>" method="post">
			<table>
				<tr>
					<th>Complaint Code<font color="red">*</font></th>
					<td><input type="text" name="complaintCode"
						placeholder="enter your complaint code"
						value="<%=DataUtility.getStringData(bean.getComplaintCode())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("complaintCode", request)%></td>
				</tr>

				<tr>
					<th>Issue Category<font color="red">*</font></th>
					<td><input type="text" name="issueCategory"
						placeholder="enter your issue category"
						value="<%=DataUtility.getStringData(bean.getIssueCategory())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("issueCategory", request)%></td>
				</tr>

				<tr>
					<th>Ward Number<font color="red">*</font></th>
					<td><input type="number" name="wardNumber"
						placeholder="enter your ward number"
						value="<%=DataUtility.getStringData(bean.getWardNumber())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("wardNumber", request)%></td>
				</tr>

				<tr>
					<th>Complaint Date<font color="red">*</font></th>
					<td><input type="date" name="complaintDate"
						placeholder="enter your complaint date"
						value="<%=DataUtility.getStringData(bean.getComplaintDate())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("complaintDate", request)%></td>
				</tr>

				<tr>
					<th>Resolution Status<font color="red">*</font></th>
					<td><input type="text" name="resolutionStatus"
						placeholder="enter your resolution status"
						value="<%=DataUtility.getStringData(bean.getResolutionStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("resolutionStatus", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>
                  
                  <tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=PublicComplaintCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>