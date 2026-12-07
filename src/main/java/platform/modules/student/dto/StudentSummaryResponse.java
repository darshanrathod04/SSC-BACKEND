package platform.modules.student.dto;

import java.util.List;

/**
 * Standard API shape for student data.
 *
 * Contract notes (consumed by website AND mobile app - do not rename keys):
 *  - "xp" is a legacy alias of "experiencePoints" (older scripts read either)
 *  - "rank" is the live leaderboard position (1 = highest XP), null when not computed
 *  - lazy relations (skillAudits) are never serialized; only verified skill names
 */
public class StudentSummaryResponse {

    private Long id;
    private String fullName;
    private String email;
    private String role;
    private String college;
    private String mobile;
    private String skills;
    private String education;
    private String bio;
    private String profileImage;
    private Double balance;
    private Integer experiencePoints;
    private int xp;
    private List<String> verifiedSkills;
    private Long rank;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }

    public Integer getExperiencePoints() { return experiencePoints; }
    public void setExperiencePoints(Integer experiencePoints) { this.experiencePoints = experiencePoints; }

    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }

    public List<String> getVerifiedSkills() { return verifiedSkills; }
    public void setVerifiedSkills(List<String> verifiedSkills) { this.verifiedSkills = verifiedSkills; }

    public Long getRank() { return rank; }
    public void setRank(Long rank) { this.rank = rank; }
}