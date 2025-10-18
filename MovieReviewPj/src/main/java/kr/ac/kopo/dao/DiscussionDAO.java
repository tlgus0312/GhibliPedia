package kr.ac.kopo.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import kr.ac.kopo.mybatis.MyConfig;
import kr.ac.kopo.vo.DiscussionVO;


public class DiscussionDAO {
	
	private SqlSession session;
	
	public DiscussionDAO() {
		session = new MyConfig().getInstance();
	}
	//전체게시글 조회 
	public List<DiscussionVO> selectAll() throws Exception{
		List<DiscussionVO> commentList = session.selectList("kr.ac.kopo.dao.CommentDAO.selectAll");
		System.out.println(commentList);
			return commentList;
	}
	
	public void insert(DiscussionVO vo) {
		 MyConfig myConfig = new MyConfig(); // MyConfig 인스턴스 생성
	      SqlSession session = null;

	        try {
	            session = myConfig.getInstance(); // SqlSession 가져오기
	            session.insert("kr.ac.kopo.dao.CommentDAO.insert", vo);
	            session.commit(); // 트랜잭션 확정
	            System.out.println("삽입 성공: " + vo);
	        } catch (Exception e) {
	            e.printStackTrace();
	            if (session != null) {
	                session.rollback(); // 예외 발생 시 롤백
	            }
	        } finally {
	            if (session != null) {
	                session.close(); // 자원 해제
	            }
	        }
	    }
		
		/*
		 * try (SqlSession session = MyConfig.getSqlSession()) { // MyBatis Mapper 호출
		 * session.insert("kr.ac.kopo.dao.CommentDAO.insert", vo); session.commit(); //
		 * 트랜잭션 확정 System.out.println("삽입 완료: " + vo); } catch (Exception e) {
		 * e.printStackTrace(); System.out.println("삽입 실패"); }
		 */
	 
	
	
	
	
	/*
	 * public void insert(CommentVO vo) throws Exception{
	 * 
	 * CommentVO comment = new CommentVO(); comment.setUser_id("user03");
	 * comment.setMovie_title("센과 치히로의 행방불명"); comment.setReply("하하 나의 인생영화야");
	 * session.insert("kr.ac.kopo.dao.CommentDAO.insert", comment);
	 * session.commit();//insert update delete; System.out.println("삽입완료.."); }
	 */
	public DiscussionVO selectone(int commentNo) throws Exception{
	//3번 게시물을 누르면 그거에 대한 정보가 나옴 
	//게시물이 나옴 나올수 있는거는 0개에서 1개
	// 파라미터 타입이 기본자료형임  parameterType은 int에다가 넣는다.
	//CommentVO comment = session.selectOne("kr.ac.kopo.dao.CommentDAO.selectByNo", 3);
	//System.out.println(comment);
	
	DiscussionVO c = new DiscussionVO();
	c.setDiscussion_no(commentNo);
	DiscussionVO discussion = session.selectOne("kr.ac.kopo.dao.CommentDAO.selectByNo", c.getDiscussion_no());
	System.out.println(discussion);
	//에러난 이후 3값을 넣었는데도 실행이 안되가지고 왜그러지 생각했는데 생각해보니까, 
	//출력하는것을 3으로 하고 있었음 
	return discussion;
	}
	
	public void selectWhere() throws Exception{
		//영화제목이 센과 치히로일때 게시물 출력
		DiscussionVO b = new DiscussionVO();
		b.setMovie_no(21);//센과 치히로의 행방불명
		
		List<DiscussionVO> list
		=session.selectList("kr.ac.kopo.dao.CommentDAO.selectWhere", b);
		
		for(DiscussionVO discussion: list) {
			System.out.println(discussion);
		}
	}
	public void deleteComment(int discussionNo) {
		session.delete("kr.ac.kopo.dao.CommentDAO.deleteComment",discussionNo);
		session.commit();
	}
	public int update(DiscussionVO discussion) {
		int result =session.update("kr.ac.kopo.dao.CommentDAO.updateComment",discussion);	
		session.commit(); //수정후 커밋
		return result;
	}
	
	public void work() throws Exception {
		//mybatis 실행
		selectAll();
		//insert();
		//selectone();
		//selectWhere();
	}
	
	
	
	
	
}
