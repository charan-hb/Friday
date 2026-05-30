class Tv2
 {

     int tv_cost;
     String tv_brand;
     String tv_type;
  Tv2(int tv_cost,String tv_brand,String tv_type)
	 {
	    this.tv_cost=tv_cost;
       this.tv_brand=tv_brand;
	   this.tv_type=tv_type;
	 }
	 
   public static void main(String[] args)
	 {
	   Tv2 R=new Tv2(15000,"Sony","32-inch");
      System.out.println("details of Tv:");
      System.out.println(R.tv_cost);
      System.out.println(R.tv_brand);
      System.out.println(R.tv_type);
    }
  }

