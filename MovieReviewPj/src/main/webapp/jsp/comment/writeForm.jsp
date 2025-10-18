<%@page import="kr.ac.kopo.dao.CommentDAO"%>
<%@page import="kr.ac.kopo.vo.CommentVO"%>

 <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%--
	//request로 받은 commentID, userID
--%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>댓글 수정</title>
<script type="text/javascript">
function validateForm(form){
	if(form.movietitle.value==""){
		alert("영화이름을 입력하세요.");
		form.movietitle.focus();
		return false;
	}
	if(form.reply.value==""){
		alert("감상평을 입력하세요.");
		form.movietitle.focus();
		return false;
	}
}	
</script>
</head>
<body>
<h2>감상평 쓰기</h2>
<form name="writeform" method="post" action="/MovieReviewPj/comment/writeFormProcess.do"
onsubmit="return validateForm(this);">
<table border="1" width="90%">
	<tr>
		<td>영화 이름</td>
		<td>
			<input type="text" name="movie_title" style="width:90%;"/>
		</td>
	</tr>
	<tr>
		<td>감상평</td>
		<td>
			<textarea name="content" style="height: 145px; width: 1171px;">
			</textarea>
		</td>
	</tr>
	<tr>
			<td>별점</td>
		<td>
			<select name="rating" onchange="showRating(this.value)">
				<option value="">--선택--</option>
				<option value="1">1</option>
				<option value="1.5">1.5</option>
				<option value="2">2</option>
				<option value="2.5">2.5</option>
				<option value="3">3</option>
				<option value="3.5">3.5</option>
				<option value="4">4</option>
				<option value="4.5">4.5</option>
				<option value="5">5</option>
			</select>
			<div id="selectedRating" style="margin-top:5px;"></div>
		</td>
		</tr>
		<tr>
			<td colspan="2" align="center">
				<button type="submit">작성 완료</button>
				<button type="reset">다시 입력</button>
				<button type="button"onclick="location.href='list.do';">목록보기</button>
			</td>
		</tr>
</table>
<input type="hidden" name="comment_time" id="comment_time" value="" />
</form>
</body>
</html>