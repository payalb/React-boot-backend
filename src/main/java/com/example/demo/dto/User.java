package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_info")
@Where(clause = "deleted_at is null") // Soft delete filter
@SQLDelete(sql = "UPDATE user_info SET deleted_at = CURRENT_TIMESTAMP WHERE id = ?")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
 
	private String email;

    @OneToMany(cascade = {CascadeType.PERSIST,CascadeType.MERGE, CascadeType.REMOVE})
    private List<Address> addresses;
    
    // Timestamps for created and deleted. Added for auditing purposes.
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime deletedAt ;
    private LocalDateTime updatedAt;
    
    public User(String name) {
 		super();
 		this.name = name;
 	}

 	public User() {
 		super();
 	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Address> getAddresses() {
		return addresses;
	}

	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

    // getters and setters
    
}
