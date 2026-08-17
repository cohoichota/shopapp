package com.project.shopapp.services.role;

import java.util.List;

import com.project.shopapp.models.Role;
import com.project.shopapp.repositories.RoleRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService implements IRoleService {
  private final RoleRepository roleRepository;

  public List<Role> getAllRoles() {
    return roleRepository.findAll();
  }
}
