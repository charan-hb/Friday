class Demo
 {
     void area()
      {
         int b=10;
         int h=10;
         int area=b*h;
         System.out.println("area="+area);
      }
 }
 class Parallelogram
 {
 
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
         Demo Area=new Demo();
		  Area.area();
         System.out.println("--Mainend--");
     }
     
  }