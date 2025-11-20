package com.jdbcpractice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentApp {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("------STUDENTS DATABASE TABLE---------");
			System.out.println("1. Insert student");
			System.out.println("2. View All Student");
			System.out.println("3. Update student Age");
			System.out.println("4. Delete student");
			System.out.println("5. Exit");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			
			switch(choice){
			case 1 : insertStudent(sc);
			break;
			case 2 : viewStudent(sc);
			break;
			case 3 : updateStudent(sc);
			break;
			case 4 : deleteStudent(sc);
			break;
			case 5 : System.out.println("Exiting.......GoodBye");
			break;
			default:System.out.println("Invalid Choice Enter Again");
			}
		}while(choice != 5);

		sc.close();
	}

	







	//insert
	public static void insertStudent(Scanner sc) {
		// TODO Auto-generated method stub
		System.out.println("Enter Name");
		sc.next();
		String name = sc.nextLine();
		System.out.println("Enter Age");
		int age = sc.nextInt();
		
		String query = "insert into student (name, age) values(?, ?)";
		try (Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1, name);
			ps.setInt(2, age);
			
			int rows = ps.executeUpdate();
			System.out.println(rows + " rows effected successfully");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	//View Student
	public static void viewStudent(Scanner sc) {
		// TODO Auto-generated method stub
		String query = "select * from student";
		try (Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery(query)){
			
			System.out.println("\nID  | name  | age  ");
			System.out.println("----------------------");
			
			while(rs.next()) {
				System.out.println(rs.getInt("id") + "|" + rs.getString("name") + " | " + rs.getInt("age"));
				
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	

	//Update

	public static void updateStudent(Scanner sc) {
		// TODO Auto-generated method stub
		System.out.println("Enter the id");
		int id  = sc.nextInt();
		System.out.println("Enter the Age");
		int age = sc.nextInt();
		
		
		String query = "update student set age = ? where id = ?";
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, age);
			ps.setInt(2, id);
			
			int rows = ps.executeUpdate();
			if(rows> 0) {
				System.out.println(rows + " rows effected successfully");
			}
			else {
				System.out.println("No record Found with Id in update");
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
		


	//Delete
	public static void deleteStudent(Scanner sc) {
		// TODO Auto-generated method stub
		System.out.println("Enter the Id");
		int id = sc.nextInt();
		
		String query = "delete from student where id = ?";
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);	){
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println(rows + " rows effected successfully");
			}
			else {
				System.out.println("No record found with Id in delete");
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}


}
