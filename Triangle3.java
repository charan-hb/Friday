class Demo
 {
     double area()
      {
         int b=10;
         int h=10;
         double res=(1/2.0)*b*h;
         return res;
      }
}
class Triangle3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		  Demo Area=new Demo();
         double area=Area.area();
         System.out.println("area="+area);
         System.out.println("--Mainend--");
     }
     
  }