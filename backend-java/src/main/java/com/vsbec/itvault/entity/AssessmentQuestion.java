package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "assessment_questions")
public class AssessmentQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50)
    private String track;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String question;

    @Column(name = "correct_option", length = 20)
    private String correctOption;

    @Column(columnDefinition = "TEXT")
    private String optionsJson;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getTrack() { return track; }
    public void setTrack(String track) { this.track = track; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public String getCorrectOption() { return correctOption; }
    public void setCorrectOption(String correctOption) { this.correctOption = correctOption; }
    public String getOptionsJson() { return optionsJson; }
    public void setOptionsJson(String optionsJson) { this.optionsJson = optionsJson; }
}
