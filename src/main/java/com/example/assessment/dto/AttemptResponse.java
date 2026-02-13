package com.example.assessment.dto;

public class AttemptResponse {

    private Long attemptId;
    private String candidateName;
    private String candidateEmail;
    private int score;
    private String status;

    public AttemptResponse(Long attemptId,
                           String candidateName,
                           String candidateEmail,
                           int score,
                           String status) {
        this.attemptId = attemptId;
        this.candidateName = candidateName;
        this.candidateEmail = candidateEmail;
        this.score = score;
        this.status = status;
    }

	public Long getAttemptId() {
		return attemptId;
	}

	public void setAttemptId(Long attemptId) {
		this.attemptId = attemptId;
	}

	public String getCandidateName() {
		return candidateName;
	}

	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public String getCandidateEmail() {
		return candidateEmail;
	}

	public void setCandidateEmail(String candidateEmail) {
		this.candidateEmail = candidateEmail;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    
}
