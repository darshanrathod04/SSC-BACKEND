package platform.modules.auth.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String token;

    private Long studentId;

    private String name;

    private String email;

    private String role;

    private Integer xp;
}