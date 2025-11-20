package com.example.techquive.model;


	import jakarta.persistence.*;

	@Entity
	public class Result {
		    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
		    private Long id;

		    @ManyToOne
		    private User user;

		    @ManyToOne
		    private Technology technology;

		    private int correct;
		    private int incorrect;
		    private int unanswered;
		    private int totalScore;
			public Long getId() {
				return id;
			}
			public void setId(Long id) {
				this.id = id;
			}
			public User getUser() {
				return user;
			}
			public void setUser(User user) {
				this.user = user;
			}
			public Technology getTechnology() {
				return technology;
			}
			public void setTechnology(Technology technology) {
				this.technology = technology;
			}
			public int getCorrect() {
				return correct;
			}
			public void setCorrect(int correct) {
				this.correct = correct;
			}
			public int getIncorrect() {
				return incorrect;
			}
			public void setIncorrect(int incorrect) {
				this.incorrect = incorrect;
			}
			public int getUnanswered() {
				return unanswered;
			}
			public void setUnanswered(int unanswered) {
				this.unanswered = unanswered;
			}
			public int getTotalScore() {
				return totalScore;
			}
			public void setTotalScore(int totalScore) {
				this.totalScore = totalScore;
			}

}
