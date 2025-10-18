package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.dao.CommentDAO;
import kr.ac.kopo.vo.CommentVO;

public class UpdateDoController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		//폼에서 보낸 파라미터 받아오기(commentId, userId, replay)
		String commmentNo = request.getParameter("commentId");		
		String userId = request.getParameter("userId");
		String reply = request.getParameter("reply");
		
		int commentId= 0;
	
		 if(commmentNo != null && !commmentNo .isEmpty()) { 
			 commentId =Integer.parseInt(commmentNo); 
		 }
		 CommentVO comment = new CommentVO();
		 comment.setComment_no(commentId); 
		 comment.setUser_id(userId);
		 comment.setReply(reply); 
		 
		 //DAO를 통해 DB 업데이트 수행
		 CommentDAO dao= new CommentDAO();
		 System.out.println(comment);
		 int result = dao.update(comment);
		 
	 if(result > 0) {
			 
			 return "redirect:/MovieReviewPj/comment/list.do";
		 }else {
			 request.setAttribute("errorMsg","댓글 수정에 실패");
			 return "/jsp/error.jsp";
		 }
		
    }
}