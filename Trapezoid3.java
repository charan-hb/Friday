class Demo
 {
     double area()
      {  
         int a=5;
         int b=10;
         int h=10;
         double res=(1/2.0)*(a+b)*h;
         return res;
      }
}
class Trapezoid3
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