package com.telusko.quizapp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Question {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String quesTitle;
	private String opt1;
	private String opt2;
	private String opt3;
	private String opt4;
	private String correctAns;
	private String difficultyLevel;
	private String category;
	
	public Question() {
		
	}
	
	public Question(int id,String quesTitle, String opt1, String opt2, String opt3, String opt4, String correctAns,
			String difficultyLevel, String category) {
		super();
		this.id = id;
		this.quesTitle = quesTitle;
		this.opt1 = opt1;
		this.opt2 = opt2;
		this.opt3 = opt3;
		this.opt4 = opt4;
		this.correctAns = correctAns;
		this.difficultyLevel = difficultyLevel;
		this.category = category;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQuesTitle() {
		return quesTitle;
	}
	public void setQuesTitle(String quesTitle) {
		this.quesTitle = quesTitle;
	}
	public String getOpt1() {
		return opt1;
	}
	public void setOpt1(String opt1) {
		this.opt1 = opt1;
	}
	public String getOpt2() {
		return opt2;
	}
	public void setOpt2(String opt2) {
		this.opt2 = opt2;
	}
	public String getOpt3() {
		return opt3;
	}
	public void setOpt3(String opt3) {
		this.opt3 = opt3;
	}
	public String getOpt4() {
		return opt4;
	}
	public void setOpt4(String opt4) {
		this.opt4 = opt4;
	}
	public String getCorrectAns() {
		return correctAns;
	}
	public void setCorrectAns(String correctAns) {
		this.correctAns = correctAns;
	}
	public String getDifficultyLevel() {
		return difficultyLevel;
	}
	public void setDifficultyLevel(String difficultyLevel) {
		this.difficultyLevel = difficultyLevel;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "Question [id=" + id + ", quesTitle=" + quesTitle + ", opt1=" + opt1 + ", opt2=" + opt2 + ", opt3="
				+ opt3 + ", opt4=" + opt4 + ", correctAns=" + correctAns + ", difficultyLevel=" + difficultyLevel
				+ ", category=" + category + "]";
	}
	
	
	
}
