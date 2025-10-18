<%@page import="kr.ac.kopo.dao.CommentDAO"%>
<%@page import="kr.ac.kopo.vo.CommentVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"

    pageEncoding="UTF-8"%>
<%--
	//request로 받은 commentID, userID
	String comment_no = request.getParameter("comment_no");
	
	// commentId를 이용하여 DB에서 해당 댓글 정보 조회하기 (DAO 또는 Service 호출)
	CommentDAO commentDao = new CommentDAO();
	CommentVO comment = null;
	try{
		comment = commentDao.selectone(Integer.parseInt(comment_no));
	} catch(Exception e){
		e.printStackTrace();
	}
	
	pageContext.setAttribute("comment", comment);
--%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>댓글 수정</title>
</head>
<body>
<h2>댓글 수정</h2>
	<form action="/MovieReviewPj/comment/update.do">
		<!--수정시 필요한 식별자 정보-->
		<input type= "hidden" name="commentId" value="${ comment.comment_no }"/> 
		<input type= "hidden" name="userId" value="${ comment.user_id }"/> 
	
	<!-- 댓글 내용만 수정 가능 -->
	<textarea name="reply" rows="commentText" cols="5" style="width: 882px; height: 258px;">${ comment.reply }</textarea><br><br>
		<input type="submit" value="수정하기"/>
	</form>
</body>
</html>