class Demo
 {
     void area()
      {
         int r=10;
         final double pi=3.142;
         double area=(pi)*r*r;
         System.out.println("area="+area);
      }
 }
 class Circle
 {
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
        Demo Area=new Demo();
		Area.area();
         System.out.println("--Mainend--");
     }
     
  }