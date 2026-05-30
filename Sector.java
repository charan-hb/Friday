class Demo
 {
     void area()
      {
         int r=10;
         int theta=60;
         int area=theta*r*r;
         System.out.println("area="+area);
      }
 }
 class Sector
 {
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
        Area.area();
         System.out.println("--Mainend--");
     }
     
  }