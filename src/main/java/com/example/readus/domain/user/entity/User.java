package com.example.readus.domain.user.entity;

import java.time.LocalDateTime;

import com.example.readus.domain.common.entity.TimeStamp;
import com.example.readus.domain.user.enums.UserRole;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.SQLDelete;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SQLDelete(sql = "UPDATE users SET deleted_at = NOW() WHERE id = ?")
@FilterDef(name = "deletedFilter")
@Filter(name = "deletedFilter", condition = "deleted_at IS NULL")
public class User extends TimeStamp {

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true, nullable = false)
	private String email;
	@Column(unique = true, nullable = false)
	private String username;
	@Column(unique = true, nullable = false)
	private String hp;
	private String password;
	@Enumerated(EnumType.STRING)
	private UserRole role;
	private LocalDateTime accessedAt;
	private LocalDateTime deletedAt;

	@Builder
	private User(String email) {
		this.email = email;
	}
	public static User of(String email) {
		return User.builder().email(email).build();
	}

}
