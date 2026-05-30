class Demo
 {
     void area()
      {  
         int a=5;
         int b=10;
         int h=10;
         double area=(1/2.0)*(a+b)*h;
         System.out.println("area="+area);
      }
 }
 class Trapezoid
 {
 
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
        Demo Area=new Demo();
		 Area.area();
         System.out.println("--Mainend--");
     }
     
  }