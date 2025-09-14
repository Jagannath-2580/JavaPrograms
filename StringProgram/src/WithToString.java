class WithToString{  
   int rollno;  
   String name;  
   String city; 
  
   WithToString(int rollno, String name, String city){  
      this.rollno=rollno;  
      this.name=name;  
      this.city=city;  
  }  
   
   public String toString(){//overriding the toString() method  
      return rollno+" "+name+" "+city;
  }
   public static void main(String args[]){  
	  WithToString s1=new WithToString(101,"Raj","lucknow");  
	  WithToString s2=new WithToString(102,"Vijay","ghaziabad");  
     
      System.out.println(s1);//compiler writes here s1.toString()  
      System.out.println(s2);//compiler writes here s2.toString()
  }
}