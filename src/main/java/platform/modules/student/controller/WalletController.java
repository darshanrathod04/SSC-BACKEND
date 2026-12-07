package platform.modules.student.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.student.dto.StudentSummaryResponse;
import platform.modules.student.service.StudentService;

/**
 * Smart Wallet endpoints.
 *
 * Business logic lives in StudentService; this controller only translates
 * HTTP. Response bodies are StudentSummaryResponse DTOs - the wallet sync
 * payload keeps the keys the website session sync relies on
 * (id/fullName/email/role/xp/balance/profileImage).
 */
@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final StudentService studentService;

    public WalletController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/{studentId}/deduct")
    public ResponseEntity<StudentSummaryResponse> useWallet(
            @PathVariable Long studentId,
            @RequestParam Double amount) {

        return ResponseEntity.ok(studentService.deductBalance(studentId, amount));
    }

    @GetMapping("/{studentId}/sync")
    public ResponseEntity<StudentSummaryResponse> syncWallet(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getSummary(studentId));
    }

    @PostMapping("/{id}/add-xp")
    public ResponseEntity<StudentSummaryResponse> addExperience(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> payload) {

        Integer xpToAdd = payload.get("xp");
        if (xpToAdd == null || xpToAdd <= 0) {
            throw new BusinessException(ErrorCode.BUSINESS_RULE_VIOLATION,
                    "XP value must be a positive number.");
        }

        return ResponseEntity.ok(studentService.addXpDirect(id, xpToAdd));
    }
}