package kr.ac.kopo.controller;

import java.text.SimpleDateFormat;
import java.util.Date; // java.util.Date
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.dao.CommentDAO;
import kr.ac.kopo.vo.CommentVO;

public class CommentWriteFormProcessController implements Controller {

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        
        String movieTitle = request.getParameter("movie_title");
        String content = request.getParameter("content");
        // JSP 폼에서 name="rating"으로 보냈다면 여기서도 "rating"으로 받는다.
        String ratingStr = request.getParameter("rating");
        // JSP 폼에서 name="comment_time"이라면 여기서도 "comment_time"으로 받는다. 
        // 아래 코드에서는 createDate 변수명을 유지했지만 파라미터명과 일치시켜야 함.
        // 예) <input type="hidden" name="comment_time" ...> 라면:
        //     String createDate = request.getParameter("comment_time");
        //String createDate = request.getParameter("comment_create_date");
        
        CommentVO vo = new CommentVO();
        vo.setMovie_title(movieTitle);
        vo.setReply(content);
        vo.setUser_id("user_test");

        if (ratingStr != null && !ratingStr.trim().isEmpty()) {
            vo.setRating(Float.parseFloat(ratingStr));
        }

		/*
		 * if (createDate != null && !createDate.trim().isEmpty()) { //
		 * "yyyy-MM-dd HH:mm:ss" 형식 가정 SimpleDateFormat sdf = new
		 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date parsedUtilDate =
		 * sdf.parse(createDate); // java.util.Date 반환 // VO의 comment_create_date가
		 * java.sql.Date 타입이라면 변환 필요 java.sql.Date sqlDate = new
		 * java.sql.Date(parsedUtilDate.getTime()); vo.setComment_create_date(sqlDate);
		 * }
		 */
        CommentDAO dao = new CommentDAO();
        dao.insert(vo);
        int result = dao.update(vo);
      
        return "/comment/list.do";
    }
}