package com.project.app.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "classmaster")
public class ClassMaster {
	
	 @Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
	 
	 private long  id ;
	
	 private String className;
	
	 private String  classEndDate;

	 private Boolean status=false;
	 
	 @OneToMany(cascade = CascadeType.ALL)
	 @JoinColumn(name="class")
	 private List<StudyMaterial> studyMaterials;
	    
	 @OneToMany(cascade = CascadeType.ALL)
	 @JoinColumn(name="class")
	 private List<Questions> questions;
	   

}
