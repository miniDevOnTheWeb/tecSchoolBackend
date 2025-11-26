package com.tecSchool.tecSchool.entity;

import com.tecSchool.tecSchool.enums.Role;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(name = "name", nullable = false, unique = false)
	private String name;

	@Column(name = "password", nullable = false, unique = false)
	private String password;

	@Column(name = "access_key", nullable = false, unique = false)
	private String accessKey;

	@Column(name = "age", nullable = false, unique = false)
	private Integer age;

	@Enumerated(EnumType.STRING)
	@Column(name = "role", nullable = false)
	private Role role;

	// ---------- GETTERS & SETTERS ----------
	public UUID getId() { return id; }
	public void setId(UUID id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }

	public String getAccessKey() { return accessKey; }
	public void setAccessKey(String accessKey) { this.accessKey = accessKey; }

	public Integer getAge() { return age; }
	public void setAge(Integer age) { this.age = age; }

	public Role getRole() { return role; }
	public void setRole(Role role) { this.role = role; }
}
