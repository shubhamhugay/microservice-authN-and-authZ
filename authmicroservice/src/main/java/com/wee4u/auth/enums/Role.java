package com.wee4u.auth.enums;

import java.util.Set;

public enum Role {

	ADMIN(Set.of(Permissions.DELETE,Permissions.READ,Permissions.UPDATE,Permissions.WRITE)),
	USER(Set.of(Permissions.READ));
	
	private final Set<Permissions> permissions;
	
	Role(Set<Permissions> permissions)
	{
		this.permissions=permissions;
	}
	
	
	public Set<Permissions> getPermissions()
	{
		return permissions;
	}
}
