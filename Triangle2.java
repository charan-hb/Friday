class Demo
 {
     void area(int b,int h)
      {
         double area=(1/2.0)*b*h;
         System.out.println("area="+area);
      }
}
class Triangle2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		  Demo T=new Demo();
         T.area(10,15);
         System.out.println("--Mainend--");
     }
     
  }