package com.project.app.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Admin {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String email;
	private String mobile;
	private String password;
	private String profileImage;
	
//	@JsonIgnoreProperties("admin")
//	@OneToMany(mappedBy="admin" , cascade = CascadeType.ALL,fetch = FetchType.EAGER)
//	 private List<StudyMaterial> studyMaterial;
//	@JsonIgnore
//	 @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//	 private List<Questions> questions;
	

}
