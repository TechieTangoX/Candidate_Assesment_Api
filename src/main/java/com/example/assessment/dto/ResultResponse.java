package com.example.assessment.dto;

public class ResultResponse {

    private String candidateName;
    private int score;

    public ResultResponse(String candidateName, int score) {
        this.candidateName = candidateName;
        this.score = score;
    }

	public String getCandidateName() {
		return candidateName;
	}

	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

    
}
