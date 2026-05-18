package ui;

import java.time.LocalDate;
import java.util.Scanner;

import model.PassportBean;
import repository.PassportRespository;

public class PassportUI {
	
	Scanner scan = new Scanner(System.in);
	PassportRespository passRepo = new PassportRespository();
	
	public void chooseOption(int userId) {
		System.out.println("1. Create Passport\n2. Show Passport\n3. Update Passport\n4. Delete Passport");
		System.out.println("Enter Option: ");
		int option = scan.nextInt();
		switch (option) {
			case 1: createPassport(userId); break;
			case 2: getPassport(userId); break;
			case 3: break;
			case 4: break;
		}	
	}
	public void createPassport(int userId) {
		System.out.println("***Create Passport Form***");
		System.out.println("Enter Passport Type");
		String type = scan.next();
		System.out.println("Enter Passport Number : ");
		String number = scan.next();
		System.out.println("Enter Nationality");
		String nationality = scan.next();
		
		PassportBean obj = new PassportBean();
		obj.setPassportType(type);
		obj.setPassportNumber(number);
		obj.setNationality(nationality);
		obj.setIssueDate(LocalDate.now());
		
		int year = obj.getIssueDate().getYear()+5;
		int month = obj.getIssueDate().getMonth().getValue();
		int day = obj.getIssueDate().getDayOfMonth();
		
		obj.setExpiryDate(LocalDate.of(year, month, day));
		
		//System.out.println("issue : "+obj.getIssueDate());
		//System.out.println("expiry : "+obj.getExpiryDate());
		
		int i = passRepo.insertPassport(userId,obj);
		if(i>0) {
			System.out.println("Passport Create Successful!");
		}
		else {	
		}	
	}
	public void getPassport(int userId) {
		
		PassportBean userPassport = passRepo.showUserPassport(userId);
		
		if (userPassport != null) {
			System.out.println("***Your Passport Form***");
			
			String format = "%-5s %-15s %-17s %-13s %-13s";
			System.out.printf(format,"ID","PassportType","PassportNumber","IssueDate","ExpiryDate");
			
			System.out.println();
			System.out.printf(format,userPassport.getId(),userPassport.getPassportType(),
					userPassport.getPassportNumber(),userPassport.getIssueDate(),userPassport.getExpiryDate());
			
			/*System.out.print(userPassport.getId());
			System.out.print(userPassport.getPassportType());
			System.out.print(userPassport.getPassportNumber());
			System.out.print(userPassport.getIssueDate());
			System.out.print(userPassport.getExpiryDate());*/
		}
		else {
			System.out.println("Create Your Passport");
			createPassport(userId);
		}	
	}
}
