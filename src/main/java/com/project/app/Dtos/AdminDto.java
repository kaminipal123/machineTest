package com.project.app.Dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class AdminDto {
	
	private Long id;
	@NotBlank
	private String name;
	@Email(message = "Invalid user email")
	@NotBlank(message = "email is required")
	@Pattern(
	    regexp = "^[a-zA-Z0-9._%+-]+@gmail\\.com$",
	    message = "invalid email"
	)
	@Column(unique = true)
	private String email;
	
	@NotBlank(message = "required")
	@Pattern(
			regexp = "[0-9]*$",
			message = "invalid mobile"
			)
	@Size(min= 10 , max = 10)
	
	private String mobile;
	@Pattern(
		    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
		    message = "password must contain at least one uppercase, one lowercase, and one digit"
		)
    @NotBlank(message = "password is required")
	private String password;
	private String profileImage;
	
}

	
	


