package com.project.app.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Questions {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String topicName;
	private String moduleName;
	private String questions;
	private Boolean status=true;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
	private String correctOption;
	private String solution;
	 @ManyToOne
	 private Admin admin;
	
	 @ManyToOne
	 @JoinColumn(name = "class")
//	    @JsonIgnoreProperties("questions")

	 private ClassMaster classMaster;
	 
	  @ManyToOne
	  @JoinColumn(name = "subjects")
//	    @JsonIgnoreProperties("questions")
	  private Subject subjects;
	  
	  @ManyToOne
	  @JoinColumn(name = "medium")
//	    @JsonIgnoreProperties("questions")
	  private Medium medium;
}
