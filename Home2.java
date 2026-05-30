class Home2
  {
     String h_name;
     int h_cost;
     String h_color;
    Home2(String h_name,int h_cost,String h_color)
	 {
	    this.h_name=h_name;
       this.h_cost=h_cost;
	  this.h_color=h_color;
	 }
	 
   public static void main(String[] args)
	 {
	   Home2 R=new Home2("Brundhavana",20000000,"Cream");
      System.out.println("details of Home:");
      System.out.println(R.h_name);
      System.out.println(R.h_cost);
      System.out.println(R.h_color);
    }
  }
