<%@page import="in.co.rays.proj4.controller.PetAdoptionCtl"%>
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
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.PetAdoptionBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1><%=bean != null && bean.getId() > 0 ? "Update PetAdoption" : "Add PetAdoption"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.PET_ADOPTION_CTL%>" method="post">
			<table>
				<tr>
					<th>Pet Name<font color="red">*</font></th>
					<td><input type="text" name="petName"
						placeholder="enter your pet name"
						value="<%=DataUtility.getStringData(bean.getPetName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petName", request)%></td>
				</tr>

				<tr>
					<th>Pet Type<font color="red">*</font></th>
					<td><input type="text" name="petType"
						placeholder="enter your pet type"
						value="<%=DataUtility.getStringData(bean.getPetType())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petType", request)%></td>
				</tr>

				<tr>
					<th>Breed<font color="red">*</font></th>
					<td><input type="text" name="breed"
						placeholder="enter your breed"
						value="<%=DataUtility.getStringData(bean.getBreed())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("breed", request)%></td>
				</tr>

				<tr>
					<th>Age<font color="red">*</font></th>
					<td><input type="int" name="age"
						placeholder="enter your age"
						value="<%=DataUtility.getStringData(bean.getAge())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("age", request)%></td>
				</tr>

				<tr>
					<th>Adoption Status<font color="red">*</font></th>
					<td><input type="text" name="adoptionStatus"
						placeholder="enter your adoptionStatus"
						value="<%=DataUtility.getStringData(bean.getAdoptionStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("adoptionStatus", request)%></td>
				</tr>

				<tr>
					<td><input type="hidden" name="id" value="<%=bean.getId()%>"></td>
				</tr>
                  
                  <tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=PetAdoptionCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>