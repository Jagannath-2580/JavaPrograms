package com.nit.execution;

public class _02SM_NSM_Execution {
		static _02SM_NSM_Execution e1=new _02SM_NSM_Execution();
		
		static {
			System.out.println("SB");
			
		}
		
		{
			System.out.println("NSB");
		}
		
		_02SM_NSM_Execution(){
			System.out.println("constructor");
		}
		
		public static void main(String[] args) {
			System.out.println("main");
			_02SM_NSM_Execution e2 = new _02SM_NSM_Execution();
		}
		
		static int a = 10;
		int x = 20;

}
