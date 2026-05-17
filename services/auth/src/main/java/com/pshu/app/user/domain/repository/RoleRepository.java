package com.pshu.app.user.domain.repository;

import com.pshu.app.user.domain.model.Role;
import com.pshu.app.user.domain.model.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    Optional<Role> findByName(RoleType name);
}
