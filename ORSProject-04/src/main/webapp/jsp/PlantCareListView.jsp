<%@page import="in.co.rays.proj4.controller.PlantCareCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.PlantCareBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Plant Care List</title>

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
	List<PlantCareBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<PlantCareBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Plant Care List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
        
        <div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.PLANT_CARE_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.PLANT_CARE_REPORT_CTL%>?type=doc" target="_blank"
				class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>

		</div>
        
		<form action="<%=ORSView.PLANT_CARE_LIST_CTL%>" method="post">
			<table>
				<tr>
					<th>Plant Name</th>
					<td><input type="text" name="plantName" value=""
						placeholder="search by name"><input type="submit"
						name="operation" value="<%=PlantCareCtl.OP_SEARCH%>"></td>
				</tr>
			</table>
			<table border="10px" width="100%">
				<tr style="background: skyblue">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Plant Name</th>
					<th>Plant Type</th>
					<th>Watering interval</th>
					<th>Sunlight requirement</th>
					<th>Purchase Date</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					PlantCareBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getPlantName()%></td>
					<td><%=bean.getPlantType()%></td>
					<td><%=bean.getWateringinterval()%></td>
					<td><%=bean.getSunlightRequirement()%></td>
					<td><%=bean.getPurchaseDate()%></td>
					<td><a
						href="<%=ORSView.PLANT_CARE_CTL + "?id=" + bean.getId()%>">Edit</a>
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