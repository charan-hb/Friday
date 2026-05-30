class Cloth2
 {
    String c_colour;
    int c_cost;
    String c_size;
  Cloth2(int c_colour,String c_cost,String c_size)
	 {
	    this.c_cost=c_colour;
       this.c_colour=c_cost;
	   this.c_size=c_size;
	 }
	 
   public static void main(String[] args)
    {
	  Cloth2 R=new Cloth2(2000,"Red","M");
      System.out.println("details of Cloth:");
      System.out.println(R.c_colour);
      System.out.println(R.c_cost);
      System.out.println(R.c_size);
    }
  }
