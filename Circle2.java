class Demo
 {
    static void area(int r)
      {
         final double pi=3.142;
         double area=(pi)*r*r;
         System.out.println("area="+area);
      }
}
class Circle2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(10);
         System.out.println("--Mainend--");
     }
     
  }