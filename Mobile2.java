class Mobile2
 {
    int mobile_cost;
    String mobile_model;
    String mobile_color;
   Mobile2(int mobile_cost,String mobile_model,String mobile_color)
	 {
	     this.mobile_cost=mobile_cost;
         this.mobile_model=mobile_model;
         this.mobile_color=mobile_color;
	 }
   public static void main(String[] args)
    {
	   Mobile2 R=new Mobile2(12000,"vivo","blue");
      System.out.println("details of mobile:");
      System.out.println(R.mobile_cost);
      System.out.println(R.mobile_model);
      System.out.println(R.mobile_color);
    }
  }
