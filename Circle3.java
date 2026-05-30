class Demo
 {
    static double area(int r)
      {
         final double pi=3.142;
         double res=(pi)*r*r;
         return res;
      }
}
class Circle3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         double area=Area.area(10);
         System.out.println("area="+area);
         System.out.println("--Mainend--");
     }
     
  }