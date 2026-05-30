class Course2
 {
    String c_name;
    String unvir;
    int exam_cost;
    Course2(int c_name,String unvir,String exam_cost)
	 {
	    this.exam_cost=c_name;
       this.unvir=unvir;
	   this.c_name=exam_cost;
	 }
	 
   public static void main(String[] args)
	 {
	   Course2 R=new Course2(2000,"Vtu","Btech");
      System.out.println("details of Course:");
      System.out.println(R.c_name);
      System.out.println(R.unvir);
      System.out.println(R.exam_cost);
    }
  }
