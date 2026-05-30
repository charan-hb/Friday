class Employee2
 {

     int e_id;
     int e_sal;
     char e_grade;
   Employee2(int e_id,int e_sal,char e_grade)
	 {
	    this.e_id=e_id;
       this.e_sal=e_sal;
	   this.e_grade=e_grade;
	 }
	 
   public static void main(String[] args)
	 {
	   Employee2 R=new Employee2(133,50000,'A');
      System.out.println("details of Employee:");
      System.out.println(R.e_id);
      System.out.println(R.e_sal);
      System.out.println(R.e_grade);
    }
  }
