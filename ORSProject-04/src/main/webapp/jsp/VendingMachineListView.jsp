<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.VendingMachineBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Vending Machine List</title>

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
	List<VendingMachineBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<VendingMachineBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Vending Machine List</h1>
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
		<form action="<%=ORSView.VENDING_MACHINE_LIST_CTL%>" method="post">
			<table>
				<tr>
				<th>Machine Code</th>
					<td><input type="text" name="machineCode"
						placeholder="search by machine code"></td>
						<th>Total Slots</th>
						<td><input type="number"
						name="totalSlots" placeholder="search by total slots"><input
						type="submit" name="operation" value="<%=BaseCtl.OP_SEARCH%>"></td>
				</tr>
			</table>
			<table border="10px" width="100%">
				<tr style="background: skyblue" text-align="center">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Machine Code</th>
					<th>Machine Location</th>
					<th>Total Slots</th>
					<th>Available Products</th>
					<th>Machine Status</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					VendingMachineBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getMachineCode()%></td>
					<td><%=bean.getMachineLocation()%></td>
					<td><%=bean.getTotalSlots()%></td>
					<td><%=bean.getAvailableProducts()%></td>
					<td><%=bean.getMachineStatus()%></td>
					<td><a
						href="<%=ORSView.VENDING_MACHINE_CTL + "?id=" + bean.getId()%>">Edit</a>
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