class Bike2
 {
   int b_cost;
   String b_brand;
   String b_colour;
   Bike2(int b_cost,String b_brand,String b_colour)
	 {
	   this.b_cost=b_cost;
       this.b_brand=b_brand;
	   this.b_colour=b_colour;
	 }
	 
   public static void main(String[] args)
    {
	  Bike2 R=new Bike2(12000,"Hero honda","black");
      System.out.println("details of Bike:");
      System.out.println(R.b_cost);
      System.out.println(R.b_brand);
      System.out.println(R.b_colour);
    }
  }

