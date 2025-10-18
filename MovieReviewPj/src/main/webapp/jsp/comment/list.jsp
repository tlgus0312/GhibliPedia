<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="kr.ac.kopo.dao.CommentDAO" %>
<%@ page import="kr.ac.kopo.vo.CommentVO" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
	CommentDAO dao = new CommentDAO();
	List<CommentVO> commentList = dao.selectAll();
	pageContext.setAttribute("commentList",commentList);

--%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<!--  <meta http-equiv="X-UA-Compatible"content="IE=edge">-->
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>지브리피디아</title>
</head>
<body>
	<jsp:include page="/jsp/include/topMenu.jsp"/>
	<h2>나의 지브리영화에 대해 작성하기
	<button onclick="location.href='writeForm.do'">
	작성하기
	</button></h2>	
	
	<table border="1">
		<tr>
			<th>번호</th>
			<th>영화명</th>
			<th>댓글</th>
			<th>작성일</th>
			<th>자세히보기</th>
			<th>수정 / 삭제 </th>
			
		</tr>
		
	<!-- commentcontroller에서 request 설정하는 부분 -->
	<c:forEach items="${commentList}" var ="CommentVO">
		<tr>
			<td>${CommentVO.comment_no}</td>
			<td><c:out value="${CommentVO.movie_title}"/></td>
			<td>${CommentVO.reply}</td>
			<td>${CommentVO.comment_create_date}</td>
			<td><button onclick="location.href='writeDetail.do'">자세히보기</td>
			<td>
				<button onclick="location.href='updateForm.do?comment_no=${ CommentVO.comment_no }'">수정</button>
				<button onclick="if(confirm('정말 삭제하시겠습니까?'))location.href='deleteComment.do?comment_no=${CommentVO.comment_no}'">삭제</button></td>
		</tr>
	</c:forEach>
	
	</table>
</body>
</html>