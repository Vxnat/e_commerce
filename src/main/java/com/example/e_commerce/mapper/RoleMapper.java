package com.example.e_commerce.mapper;


import com.example.e_commerce.dto.request.role.RoleCreateRequest;
import com.example.e_commerce.dto.response.role.RoleResponse;
import com.example.e_commerce.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    Role toRole(RoleCreateRequest request);

    RoleResponse toRoleResponse(Role role);
}
