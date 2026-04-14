<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ page import="javaBean.Students"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>My JSP 'StudentList.jsp' starting page</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->

  </head>
  
  <body>
  <h2 align="center">学生管理系统</h2>
 
  <table align="center" border="1px">
  <tr>
  <td>学号</td>
  <td>姓名</td>
  <td>年龄</td>
  <td align="center">操作</td>
 
  </tr>
 
 	<% 
 		List slist= (ArrayList)request.getAttribute("sList"); //获取servlet传过来的学生数据
 		for(int i=0;i<slist.size();i++){ 
 		Students s = (Students)slist.get(i); 
 	%>
 			
 			
 			
 			<tr>
 			<td><%=s.getSid()%></td>
 			<td><%=s.getSname()%></td>
 		    <td><%=s.getSage()%></td>
 	 		<td><a href="Student.jsp">添加</a><a href="Update.jsp">修改</a> <a href="delete?sid=<%=s.getSid() %>">删除</a></td>
			</tr>
 			 
 
 
 		<%	  
 		} 
 	 
 	 %>
 	   </table>
  </body>
</html>
