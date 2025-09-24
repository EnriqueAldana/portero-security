package com.portero.security.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document()
@CompoundIndex(name = "idx_role_permission", def = "{'role': 1, 'permission': 1}", unique = true)
public class RolePermission {
	
	@Id
	private String _id;
	@DBRef
	@Indexed(unique = true)
	private Role role;
	
	@DBRef
	@Indexed(unique = true)
	private Permission permission;

	
	/**
	 * @param _id
	 * @param role
	 * @param permission
	 */
	public RolePermission() {

	}


	/**
	 * @param role
	 * @param permission
	 */
	public RolePermission(Role role, Permission permission) {
		this.role = role;
		this.permission = permission;
	}


	public String get_id() {
		return _id;
	}



	public Role getRole() {
		return role;
	}


	public void setRole(Role role) {
		this.role = role;
	}


	public Permission getPermission() {
		return permission;
	}


	public void setPermission(Permission permission) {
		this.permission = permission;
	}


	
	

	
	
	
}
