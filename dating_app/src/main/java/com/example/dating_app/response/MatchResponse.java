package com.example.dating_app.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class MatchResponse {

    private Long id;
    private String name;
    private String summary;
    private String publicSummary;
    private String sign;
    private long matchPercentage;
    private List<String> languages;
    private List<String> lookingFor;
    private String education;
    private int height;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public long getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(long matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public String getPublicSummary() {
        return publicSummary;
    }
    public void setPublicSummary(String publicSummary) {
        this.publicSummary = publicSummary;
    }

    public String getSign() {
        return sign;
    }
    public void setSign(String sign) {
        this.sign = sign;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public List<String> getLookingFor() {
        return lookingFor;
    }

    public void setLookingFor(List<String> lookingFor) {
        this.lookingFor = lookingFor;
    }
    public String getEducation() {
        return education;
    }
    public void setEducation(String education) {
        this.education = education;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }


    public MatchResponse(Long id,
                         String name,
//                         String summary,
                         String publicSummary,
                         String sign,
                         long matchPercentage,
                         List<String> languages,
                         List<String> lookingFor,
                         String education,int height) {

        this.id = id;
        this.name = name;
//        this.summary = summary;
        this.publicSummary = publicSummary;
        this.sign = sign;
        this.matchPercentage = matchPercentage;
        this.languages = languages;
        this.lookingFor = lookingFor;
        this.education = education;
        this.height=height;
    }

    public MatchResponse(Long id, String name, String summary, String publicSummary, long matchPercentage) {
        this.id = id;
        this.name = name;
        this.summary = summary;
        this.publicSummary = publicSummary;

        this.matchPercentage = matchPercentage;
    }

}
