package kr.ac.kopo.vo;

import java.sql.Date;

import oracle.sql.NUMBER;

public class DiscussionVO {
	private int discussion_no;
	private int user_id;
	private int movie_no;
	private String content;
	private int parent_id;
	private int parent_comment_id;
	private Date discussion_create_date;
	
	public DiscussionVO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DiscussionVO(int discussion_no, int user_id, int movie_no, String content, int parent_id,
			int parent_comment_id, Date discussion_create_date) {
		super();
		this.discussion_no = discussion_no;
		this.user_id = user_id;
		this.movie_no = movie_no;
		this.content = content;
		this.parent_id = parent_id;
		this.parent_comment_id = parent_comment_id;
		this.discussion_create_date = discussion_create_date;
	}

	public int getDiscussion_no() {
		return discussion_no;
	}

	public void setDiscussion_no(int discussion_no) {
		this.discussion_no = discussion_no;
	}

	public int getUser_id() {
		return user_id;
	}

	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	public int getMovie_no() {
		return movie_no;
	}

	public void setMovie_no(int movie_no) {
		this.movie_no = movie_no;
	}

	public String getContent() {
		return content;
	}

	
	public void setContent(String content) {
		this.content = content;
	}

	public int getParent_id() {
		return parent_id;
	}

	public void setParent_id(int parent_id) {
		this.parent_id = parent_id;
	}

	public int getParent_comment_id() {
		return parent_comment_id;
	}

	public void setParent_comment_id(int parent_comment_id) {
		this.parent_comment_id = parent_comment_id;
	}

	public Date getDiscussion_create_date() {
		return discussion_create_date;
	}

	public void setDiscussion_create_date(Date discussion_create_date) {
		this.discussion_create_date = discussion_create_date;
	}

	@Override
	public String toString() {
		return "DiscussionVO [discussion_no=" + discussion_no + ", user_id=" + user_id + ", movie_no=" + movie_no
				+ ", content=" + content + ", parent_id=" + parent_id + ", parent_comment_id=" + parent_comment_id
				+ ", discussion_create_date=" + discussion_create_date + "]";
	}
	
			
	
}