package platform.modules.auth.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import platform.modules.student.entity.Student;
import platform.modules.student.repository.StudentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Student student = studentRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Student not found"));

        return new User(
                student.getEmail(),
                student.getPassword(),
                List.of(
                        new SimpleGrantedAuthority(
                                "ROLE_" + student.getRole()
                        )
                )
        );
    }
}