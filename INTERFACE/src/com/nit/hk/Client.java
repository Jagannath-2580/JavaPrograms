package com.nit.hk;
import java.util.*;

public interface Client {
	
	void input();
	
	void output();

}


class Jaga implements Client{
	
	String name;
	double salary;
	
	
	public void input() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter User name:");
		name=s.nextLine();
		
		System.out.println("Enter Salary:");
		salary=s.nextDouble();
		
	}


	public void output() {
		
		System.out.println(name+" "+salary);
		
	}
	
	public static void main(String[] args) {
		Client r=new Jaga();
		r.input();
		r.output();
	}
}
