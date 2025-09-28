package effective.mobile.bank.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import effective.mobile.bank.entitiy.Role;
import effective.mobile.bank.repositories.RoleRepository;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;

    public Role getUserRole() {
        return roleRepository.findByName("ROLE_USER").get();
    }
}
