<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.BillboardBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vending Machine List</title>

<style>
table th, table td {
	text-align: center;
	vertical-align: middle;
}
</style>
</head>
<body>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<BillboardBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<BillboardBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Bill Board List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<%-- <div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.PUBLIC_COMPLAINT_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.PUBLIC_COMPLAINT_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>

		</div>
 --%>
		<form action="<%=ORSView.BILL_BOARD_LIST_CTL%>" method="post">
			<table>
				<tr>
					<th>Billboard Code</th>
					<td><input type="text" name="billboardCode"
						placeholder="search by bill board code"></td>
					<td><input type="submit" name="operation"
						value="<%=BaseCtl.OP_SEARCH%>"></td>
				</tr>
			</table>
			<table border="10px" width="100%">
				<tr style="background: skyblue" text-align="center">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Billboard Code</th>
					<th>Location</th>
					<th>Width</th>
					<th>Height</th>
					<th>Monthlty Rent</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					BillboardBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getBillBoardCode()%></td>
					<td><%=bean.getLocation()%></td>
					<td><%=bean.getWidth()%></td>
					<td><%=bean.getHeight()%></td>
					<td><%=bean.getMonthlyRent()%></td>
					<td><a
						href="<%=ORSView.BILL_BOARD_CTL + "?id=" + bean.getId()%>">Edit</a>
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