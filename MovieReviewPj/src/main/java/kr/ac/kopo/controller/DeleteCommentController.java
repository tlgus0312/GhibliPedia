package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.dao.CommentDAO;
import kr.ac.kopo.vo.CommentVO;

public class DeleteCommentController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String commentNoStr = request.getParameter("comment_no");
		int commentNo = Integer.parseInt(commentNoStr);
		
		CommentDAO commentDAO = new CommentDAO();
		commentDAO.deleteComment(commentNo);
		
		//삭제 후 리스트 페이지로 리다이렉트
		return "/comment/list.do";
	}

}
