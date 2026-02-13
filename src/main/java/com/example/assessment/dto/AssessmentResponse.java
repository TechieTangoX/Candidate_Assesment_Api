package com.example.assessment.dto;

public class AssessmentResponse {

    private Long id;
    private String title;
    private int duration;
    private int totalMarks;

    public AssessmentResponse(Long id, String title, int duration, int totalMarks) {
        this.id = id;
        this.title = title;
        this.duration = duration;
        this.totalMarks = totalMarks;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public int getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(int totalMarks) {
		this.totalMarks = totalMarks;
	}

    
}
