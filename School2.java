class School2
 {

     String sname;
     char sgrade;
     int sstrength;
   School2(String sname,char sgrade,int sstrength)
	 {
	    this.sname=sname;
       this.sgrade=sgrade;
	   this.sstrength=sstrength;
	 }
	 
   public static void main(String[] args)
	 {
	   School2 R=new School2("Rotary school",'A',2000);
      System.out.println("details of School:");
      System.out.println(R.sname);
      System.out.println(R.sgrade);
      System.out.println(R.sstrength);
    }
  }

