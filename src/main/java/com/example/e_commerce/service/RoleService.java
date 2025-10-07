package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.role.RoleCreateRequest;
import com.example.e_commerce.dto.response.role.RoleResponse;
import com.example.e_commerce.entity.Role;
import com.example.e_commerce.enums.RoleName;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.RoleMapper;
import com.example.e_commerce.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class RoleService {

    RoleRepository roleRepository;
    RoleMapper roleMapper;

    @PreAuthorize("hasRole('ADMIN')")
    public RoleResponse createRole(RoleCreateRequest request) {
        RoleName roleName = RoleName.valueOf(request.getName()); // chuyển từ String sang enum

        if (roleRepository.existsById(roleName))
            throw new AppException(ErrorCode.ROLE_EXISTED);

        Role role = Role.builder()
                .name(roleName)
                .build();

        return roleMapper.toRoleResponse(roleRepository.save(role));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<RoleResponse> getRoles(){
        return roleRepository.findAll().stream().map(roleMapper::toRoleResponse).toList();
    }
}
