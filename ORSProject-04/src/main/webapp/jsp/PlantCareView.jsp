<%@page import="in.co.rays.proj4.controller.PlantCareCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.PlantCareBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update PlantCare" : "Add PlantCare"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.PLANT_CARE_CTL%>" method="post">
			<table>
				<tr>
					<th>Plant Name<font color="red">*</font></th>
					<td><input type="text" name="plantName"
						value="<%=DataUtility.getStringData(bean.getPlantName())%>"
						placeholder="enter your plant name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("plantName", request)%>
					</td>
				</tr>

				<tr>
					<th>Plant Type<font color="red">*</font></th>
					<td><input type="text" name="plantType"
						value="<%=DataUtility.getStringData(bean.getPlantType())%>"
						placeholder="enter your plant type"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("plantType", request)%></td>
				</tr>

				<tr>
					<th>Watering Interval<font color="red">*</font></th>
					<td><input type="number" name="wateringinterval"
						value="<%=DataUtility.getStringData(bean.getWateringinterval())%>"
						placeholder="enter your watering interval"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("wateringinterval", request)%></td>
				</tr>

				<tr>
					<th>Sunlight Requirement<font color="red">*</font></th>
					<td><input type="text" name="sunlightRequirement"
						value="<%=DataUtility.getStringData(bean.getSunlightRequirement())%>"
						placeholder="enter your sunlight requirement"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("sunlightRequirement", request)%></td>
				</tr>

				<tr>
					<th>Purchase Date<font color="red">*</font></th>
					<td><input type="date" name="purchaseDate"
						value="<%=DataUtility.getStringData(bean.getPurchaseDate())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("purchaseDate", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=PlantCareCtl.OP_SAVE%>"></td>

				</tr>

			</table>
		</form>

	</div>
<%@include file="Footer.jsp"%>
</body>
</html>