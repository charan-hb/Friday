class Car2
 {
    int car_cost;
    String car_model;
    String car_type;
   Car2(int car_cost,String car_model,String car_type)
	 {
	    this.car_cost=car_cost;
       this.car_model=car_model;
	   this.car_type=car_type;
	 }
	 
   public static void main(String[] args)
    {
	  Car2 R=new Car2(10000000,"Creta","SUV");
      System.out.println("details of car:");
      System.out.println(R.car_cost);
      System.out.println(R.car_model);
      System.out.println(R.car_type);
    }
  }
