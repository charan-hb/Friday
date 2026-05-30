class Demo
 {
     void area(int a,int b,int h)
      {  
         double area=(1/2.0)*(a+b)*h;
         System.out.println("area="+area);
      }
}
class Trapezoid2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(5,22,66);
         System.out.println("--Mainend--");
     }
     
  }