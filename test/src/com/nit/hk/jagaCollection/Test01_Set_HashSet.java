package com.nit.hk.jagaCollection;
import java.util.HashSet;

public class Test01_Set_HashSet {
	public static void main(String[] args) {
		HashSet<Object> hs=new HashSet<>();
		System.out.println("size"+hs.size());
		System.out.println(hs);
		
		//formula for storing objects in in HashSet is 
		//obj.hashCode()%HS Capacity =>

        System.out.print(hs.add("a")); 	
        System.out.println("\t" + hs); 
					//e1.hashCode() => 97 => 97%16 => index 1 
					//=> bucket is not found
					//=>new bucket is created and directly stored

        System.out.print(hs.add("b")); 	
        System.out.println("\t" + hs); 
					//e2.hashCode() => 98 => 98%16 => index 2 
					//=> bucket is not found
					//=> new bucket is created and directly stored

        System.out.print(hs.add(5)); 	
        System.out.println("\t" + hs); //5%16 => 5
				//e3.hashCode() => 5 => 5%16 => index 5 
				//=> bucket is not found
				//=> new bucket is created and directly stored
        System.out.print(hs.add(6.7)); 	
        System.out.println("\t" + hs); 
				//e3.hashCode() => -1932132351 => -1932132351%16 
				//				=> -15 => ~-15 => index 14 
				//=> bucket is not found
				//=> new bucket is created and directly stored
        System.out.print(hs.add('p')); 	
        System.out.println("\t" + hs); 
				//e4.hashCode() => 112=> 112%16 => index 0 
				//=> bucket is not found
				//=> new bucket is created and directly stored
        System.out.print(hs.add(true)); 
        System.out.println("\t" + hs); 
				//e5.hashCode() => 1231=> 1231%16 => index 15 
				//=> bucket is not found
				//=> new bucket is created and directly stored
        System.out.print(hs.add(null)); 
        System.out.println("\t" + hs); 
				//e6.hashCode() => 0=> 0%16 => index 0
				//=> bucket is found
				//=> e6(null) == e4('p') => false => unique
				//=> stored in 0 index bucket after last element 'p'
        System.out.print(hs.add(97)); 	
        System.out.println("\t" + hs); //0%16 => 0
				//e7.hashCode() => 97=> 97%16 => index 1
				//=> bucket is found
					//=> e7(97) == e1("a") => false 
					//=> e7(97).equals(e1("a"); => false => unique
				//=> stored in 1 index bucket after last element "a"
        System.out.print(hs.add(98)); 	
        System.out.println("\t" + hs); //0%16 => 0
				//e8.hashCode() => 98=> 98%16 => index 2
				//=> bucket is found
					//=> e8(98) == e2("b") => false 
					//=> e8(98).equals(e2("b"); => false => unique
				//=> e8 is stored in 2 index bucket after last element "b"
        System.out.print(hs.add("a")); 	
        System.out.println("\t" + hs); 
				//e9.hashCode() => 97 => 97%16 => 1 
				//=> bucket is found
					//e9("a") == e1("a") => true => duplicate 
					//=> not stored
        System.out.print(hs.add(new String("a"))); 	
        System.out.println("\t" + hs); 
				//e10.hashCode() => 97 => 97%16 => 1 
				//=> bucket is found
					//e10(new String("a")) == e1("a") => false
					//e10(new String("a")).equals(e1("a"))=>true=>duplicate
				//=> not stored

        System.out.print(hs.add(97)); 	
        System.out.println("\t" + hs);

        //System.out.print(hs.add(new Integer(97))); 	
        //System.out.println("\t" + hs); 
				
        System.out.println("\nsize: " + hs.size());
		
		
	}

}
