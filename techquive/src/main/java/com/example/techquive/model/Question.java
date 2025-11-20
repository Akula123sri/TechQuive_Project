package com.example.techquive.model;

	import jakarta.persistence.*;

	@Entity
	public class Question {
		    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
		    private Long id;

		    @ManyToOne
		    @JoinColumn(name = "technology_id")
		    private Technology technology;

		    @Column(length = 1000)
		    private String questionText;
		    @Column(name = "option_a")
		    private String optionA;
		    @Column(name = "option_b")
		    private String optionB;
		    @Column(name = "option_c")
		    private String optionC;
		    @Column(name = "option_d")
		    private String optionD;

		    // store correct option as "A" / "B" / "C" / "D"
		    private String correctAnswer;

			public Long getId() {
				return id;
			}

			public void setId(Long id) {
				this.id = id;
			}

			public Technology getTechnology() {
				return technology;
			}

			public void setTechnology(Technology technology) {
				this.technology = technology;
			}

			public String getQuestionText() {
				return questionText;
			}

			public void setQuestionText(String questionText) {
				this.questionText = questionText;
			}

			public String getOptionA() {
				return optionA;
			}

			public void setOptionA(String optionA) {
				this.optionA = optionA;
			}

			public String getOptionB() {
				return optionB;
			}

			public void setOptionB(String optionB) {
				this.optionB = optionB;
			}

			public String getOptionC() {
				return optionC;
			}

			public void setOptionC(String optionC) {
				this.optionC = optionC;
			}

			public String getOptionD() {
				return optionD;
			}

			public void setOptionD(String optionD) {
				this.optionD = optionD;
			}

			public String getCorrectAnswer() {
				return correctAnswer;
			}

			public void setCorrectAnswer(String correctAnswer) {
				this.correctAnswer = correctAnswer;
			}
		

	    
	

}
