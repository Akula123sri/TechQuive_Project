package com.example.techquive.model;
import jakarta.persistence.*;
@Entity
@Table(name="user")
public class User {
	    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(unique = true, nullable = false)
	    private String username;

	    @Column(unique = true, nullable = false)
	    private String email;

	    // store temporary OTP
	    private String otp;

	    // selected technology id (optional duplicate for convenience)
	    private Long selectedTechnologyId;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getOtp() {
			return otp;
		}

		public void setOtp(String otp) {
			this.otp = otp;
		}

		public Long getSelectedTechnologyId() {
			return selectedTechnologyId;
		}

		public void setSelectedTechnologyId(Long selectedTechnologyId) {
			this.selectedTechnologyId = selectedTechnologyId;
		}
	

	    
	

}
