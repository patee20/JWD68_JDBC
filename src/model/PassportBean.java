package model;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PassportBean {
	
	private int id;
	private String passportType;
	private String passportNumber;
	private String nationality;
	private LocalDate issueDate;
	private LocalDate expiryDate;

}
