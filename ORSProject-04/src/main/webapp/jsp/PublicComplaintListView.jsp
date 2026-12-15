<%@page import="in.co.rays.proj4.controller.BaseCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.PublicComplaintBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Public Complaint List</title>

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
	List<PublicComplaintBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<PublicComplaintBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Public Complaint List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.PUBLIC_COMPLAINT_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.PUBLIC_COMPLAINT_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>

		</div>

		<form action="<%=ORSView.PUBLIC_COMPLAINT_LIST_CTL%>" method="post">
			<table>
				<tr>
					<td><input type="text" name="complaintCode"
						placeholder="search by complain code"><input type="number"
						name="wardNumber" placeholder="search by ward number"><input
						type="submit" name="operation" value="<%=BaseCtl.OP_SEARCH%>"></td>
				</tr>
			</table>
			<table border="10px" width="100%">
				<tr style="background: skyblue" text-align="center">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Complaint Code</th>
					<th>Issue Category</th>
					<th>Ward Number</th>
					<th>Complaint Date</th>
					<th>Resolution Status</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					PublicComplaintBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getComplaintCode()%></td>
					<td><%=bean.getIssueCategory()%></td>
					<td><%=bean.getWardNumber()%></td>
					<td><%=bean.getComplaintDate()%></td>
					<td><%=bean.getResolutionStatus()%></td>
					<td><a
						href="<%=ORSView.PUBLIC_COMPLAINT_CTL + "?id=" + bean.getId()%>">Edit</a>
					</td>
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