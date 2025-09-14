package com.nit.execution;

public class _03NSM_Execution {
	int x =  10;
	
	{
		System.out.println("NSB");
	}
	
	_03NSM_Execution(){
		System.out.println("NPC");
	}
	
	_03NSM_Execution(int x){
		System.out.println("IPC");	
	}
	
	{
		System.out.println("NSB2");
	}
	
	int y = 20;
	
	{
		System.out.println("NSB3");
	}
	
	public static void main(String[] args) {
		_03NSM_Execution e1 = new _03NSM_Execution();
	}
	

}
