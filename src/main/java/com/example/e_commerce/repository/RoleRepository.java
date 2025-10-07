package com.example.e_commerce.repository;

import com.example.e_commerce.entity.Role;
import com.example.e_commerce.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, RoleName> {
}
