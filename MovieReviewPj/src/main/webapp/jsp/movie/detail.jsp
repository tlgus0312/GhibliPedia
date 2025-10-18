<%@page import="kr.ac.kopo.vo.MovieVO"%>
<%@page import="java.util.List"%>
<%@page import="kr.ac.kopo.dao.MovieDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
//서버에서 전달된 영화 정보를 가져온다.
MovieVO movie = (MovieVO) request.getAttribute("movie");
%>
<html>
<head>
<meta charset="UTF-8">
<title><%=movie != null ? movie.getMovie_title() + "-지브리피디아" : "영화상세"%></title>


</head>
<body>
	<header class="header">
		<h1>영화 상세페이지</h1>
	</header>
	
	<main class="movie-detail">
		<div class="movie-detail_container">
			<div class="movie-detail_poster">
				<img src="<%=movie.getMovie_poster()%>" alt="<%=movie.getMovie_title()%>">
			</div>
			
			<div class="movie-detail_info">
				<h2 class="movie-detail_title">${movie.movie_title}</h2>
				<p class="movie-detail_runtime">상영 시간:<%=movie.getMovie_runtime()%> 분</p>
				<p class="movie-detail_platform">플렛폼: ${movie.movie_platform} </p>
				<p class="movie-detail_release">개봉일: ${movie.release_date}</p>
				<p class="movie-detail_rating">평균 평점:	${movie.rating_avg}</p>
			</div>
		</div>
		
		<section class="movie-detail_comments"></section>
		
	</main>
	
	<%-- <h1>영화 상세 페이지</h1>
	<p>${movie.movie_title}</p>
	<h2>${movie.movie_title}상세페이지</h2>
	<img src="${movie.movie_poster}" alt="${movie.movie_title}" />
	${movie.movie_runtime} ${movie.movie_platform} ${movie.release_date}
	${movie.rating_avg}
 	--%>
 
 </body>
</html>