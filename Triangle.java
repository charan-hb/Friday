class Demo
 {
     void area()
      {
         int b=10;
         int h=10;
         double area=(1/2.0)*b*h;
         System.out.println("area="+area);
      }
 }
	  class Triangle
	  {
	  
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
          Demo T=new Demo();
		  T.area();
         System.out.println("--Mainend--");
     }
     
  }