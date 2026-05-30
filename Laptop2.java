class Laptop2
 {

    String l_name;
    int l_cost;
   String l_brand;
    Laptop2(String l_name,int l_cost,String l_brand)
	 {
	   this.l_name=l_name;;
       this.l_cost=l_cost;
	   this.l_brand=l_brand;
	 }
	 
   public static void main(String[] args)
	 {
	   Laptop2 R=new Laptop2("Btech",15000,"HP");
      System.out.println("details of Laptop:");
      System.out.println(R.l_name);
      System.out.println(R.l_cost);
      System.out.println(R.l_brand);
    }
  }
