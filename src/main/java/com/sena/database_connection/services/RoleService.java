package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sena.database_connection.entities.Role;
import com.sena.database_connection.repositories.RoleRepository;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    public Optional<Role> findById(Long id) {
        return roleRepository.findById(id);
    }

    public Role save(Role role) {
        return roleRepository.save(role);
    }

    public Optional<Role> update(Long id, Role roleDetails) {
        return roleRepository.findById(id).map(existingRole -> {
            existingRole.setName(roleDetails.getName());
            return roleRepository.save(existingRole);
        });
    }

    public boolean delete(Long id) {
        return roleRepository.findById(id).map(role -> {
            roleRepository.delete(role);
            return true;
        }).orElse(false);
    }
}
