package com.project.app.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter 
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Medium {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id ;
	
	private String medium;
	
	private boolean status= true;
	
	@OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="medium")
    private List<StudyMaterial> studyMaterials;
    
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="medium")
    private List<Questions> questions;
	
	

}
