<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.OnlineShoppingBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Shopping List</title>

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
	List<OnlineShoppingBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<OnlineShoppingBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Online Shopping List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		
		<form action="<%=ORSView.ONLINE_SHOPPING_LIST_CTL%>" method="post">
		<table>
		<tr>
		<td><input type="text" name="name" placeholder="search by name"><input type="text" name="category" placeholder="search by category"><input type="submit" name="operation" value="<%=BaseCtl.OP_SEARCH%>"></td>
		
		</table>
			<table border="10px" width="100%">
				<tr style="background: skyblue">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>Name</th>
					<th>Price</th>
					<th>Category</th>
					<th>Stock</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					OnlineShoppingBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getPrice()%></td>
					<td><%=bean.getCategory()%></td>
					<td><%=bean.getStock()%></td>
					<td><a href="<%=ORSView.ONLINE_SHOPPING_CTL + "?id=" + bean.getId()%>">Edit</a>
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