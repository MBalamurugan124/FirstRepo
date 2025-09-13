package com.test;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Management {

	public static void main(String args[]) throws UnknownHostException {
		Scanner scan =new Scanner(System.in);
		System.out.println("Enter an school name ");
		String School =scan.nextLine();
		School initial = new School();
		initial.data();
	
		InetAddress inet = InetAddress.getLocalHost();
		System.out.println(inet.getHostAddress() +" | "+inet.getHostName());
		School ssms = new School();
		ssms.schoolname = "saras";
		ssms.data();
		
		
		
	}
}
