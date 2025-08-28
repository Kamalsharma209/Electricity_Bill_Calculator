package com.wipro.eb.main;

import java.util.Scanner;

import com.wipro.eb.service.ConnectionService;

public class EBMain {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in) ;
		System.out.print("Enter current month readings : ");
		int currentMonthReading = scanner.nextInt() ;
		System.out.print("Enter previous month readings : ");
		int previousMonthReading = scanner.nextInt() ;
		scanner.nextLine() ;
		System.out.print("Enter connection type : ");
		String connectionType = scanner.next() ;
		
		ConnectionService connectionService = new ConnectionService();
		System.out.println( connectionService.generateBill(currentMonthReading, previousMonthReading, connectionType));
		
		
	}
}
