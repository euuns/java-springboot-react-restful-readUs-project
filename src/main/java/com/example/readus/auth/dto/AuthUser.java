package com.example.readus.auth.dto;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.example.readus.domain.user.enums.UserRole;
import com.example.readus.domain.user.exception.InvalidUserRoleException;

import lombok.Getter;

@Getter
public class AuthUser {

	private final Long id;
	private final String email;
	private final String username;
	private final Collection<? extends GrantedAuthority> authorities;

	public AuthUser(Long id, String email, UserRole userRole, String username) {
		this.id = id;
		this.email = email;
		this.authorities = List.of(new SimpleGrantedAuthority(userRole.name()));
		this.username = username;
	}

	public UserRole getRole(){
		return authorities.stream().map(GrantedAuthority::getAuthority)
			.map(UserRole::of).findFirst().orElseThrow(InvalidUserRoleException::new);
	}
}
