package platform.modules.student.dto;

import org.springframework.stereotype.Component;

import platform.modules.student.entity.Student;

/**
 * Maps Student entities onto the API-facing StudentSummaryResponse.
 *
 * Rank is optional: pass it when it is known (profile/detail views); applicant
 * lists skip the extra query by leaving it null.
 */
@Component
public class StudentSummaryMapper {

    public StudentSummaryResponse toSummary(Student student) {
        return toSummary(student, null);
    }

    public StudentSummaryResponse toSummary(Student student, Long rank) {
        StudentSummaryResponse response = new StudentSummaryResponse();

        response.setId(student.getId());
        response.setFullName(student.getFullName());
        response.setEmail(student.getEmail());
        response.setRole(student.getRole());
        response.setCollege(student.getCollege());
        response.setMobile(student.getMobile());
        response.setSkills(student.getSkills());
        response.setEducation(student.getEducation());
        response.setBio(student.getBio());
        response.setProfileImage(student.getProfileImage());
        response.setBalance(student.getBalance());

        int xp = student.getExperiencePoints();
        response.setExperiencePoints(xp);
        response.setXp(xp);

        // Touches the lazy collection - call within a transaction.
        response.setVerifiedSkills(student.getVerifiedSkills());

        response.setRank(rank);

        return response;
    }
}