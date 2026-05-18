package ui;

import java.util.Scanner;

import model.LoginBean;
import model.userBean;
import repository.UserRespository;

public class UserUI {
	
	UserRespository userRepo = new UserRespository();
	Scanner scan = new Scanner(System.in);
	PassportUI passUI = new PassportUI();
	
	public void chooseOption() {
		System.out.println("1. Register\n2. Login");
		//System.out.println("Enter Option");
		int option = scan.nextInt();
		scan.nextLine();
		switch (option) {
			case 1: inputUserInfo(); break;
			case 2: loginUser();	break;
		}
	}
	
	public void inputUserInfo() {
		
		System.out.println("***Register Form***");
		System.out.println("Enter Name : ");
		String name = scan.nextLine();
		System.out.println("Enter Email : ");
		String email = scan.nextLine();
		System.out.println("Enter Password : ");
		String password = scan.nextLine();
		
		userBean obj = new userBean();
		obj.setName(name);
		obj.setEmail(email);
		obj.setPassword(password);
		
		int i = userRepo.insertUser(obj);
		//System.out.println("i : "+i);
		if(i>0) {
			loginUser();
		}
	}
	
	public void loginUser() {
		
		System.out.println("***Login Form***");
		System.out.println("Enter Email : ");
		String email = scan.nextLine();
		System.out.println("Enter Password : ");
		String password = scan.nextLine();
		
		LoginBean obj = new LoginBean();
		obj.setEmail(email);
		obj.setPassword(password);
		
		userBean user = userRepo.loginUser(obj);
		
		if(user==null){
			
			System.err.println("Login Fail!");
			System.out.println();
			inputUserInfo();
			
		}else {
			System.out.println("Login Success!");
			passUI.chooseOption(user.getId());
		}	
	}
}
