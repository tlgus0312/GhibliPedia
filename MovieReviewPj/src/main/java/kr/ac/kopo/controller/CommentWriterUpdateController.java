package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.dao.CommentDAO;
import kr.ac.kopo.vo.CommentVO;

public class CommentWriterUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		//요청으로부터 comment_no 파라미터를 받아옵니다. 
		String commentNo=request.getParameter("comment_no");
		
		//Dao를 사용하여 댓글 정보 수정합니다. 
		CommentDAO commentDao = new CommentDAO();
		CommentVO comment = null;
		try {
            comment = commentDao.selectone(Integer.parseInt(commentNo));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 조회한 댓글 정보를 request에 저장합니다.
        request.setAttribute("comment", comment);

        // 수정 폼으로 이동
        return "/jsp/comment/updateForm.jsp";
    }
}