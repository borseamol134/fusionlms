package com.fusionlms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fusionlms.entity.Role;
import com.fusionlms.repository.RoleRepository;
import com.fusionlms.service.RoleService;

@Component
public class RoleServiceImpl implements RoleService {
	
	@Autowired
	private RoleRepository roleRepository;

	 public RoleServiceImpl(RoleRepository roleRepository) {
	        this.roleRepository = roleRepository;
	    }

	    @Override
	    public List<Role> getAllRoles() {
	        return roleRepository.findAll();
	    }

	    @Override
	    public Role getRoleById(Long id) {
	        return roleRepository.findById(id).orElse(null);
	    }
	}
	


