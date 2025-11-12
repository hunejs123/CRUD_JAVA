package com.project.JavaBackend.repositories;

import com.project.JavaBackend.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}

