package com.fusionlms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fusionlms.entity.Role;

@Service
public interface RoleService {
	
	List<Role> getAllRoles();
    
	Role getRoleById(Long id);
	

}
