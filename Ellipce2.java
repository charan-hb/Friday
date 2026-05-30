class Demo
 {
     void area(int a,int b)
      {
         final double pi=3.142;
         double area=pi*b*a;
         System.out.println("area="+area);
      }
}
class Ellipce2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(4,6);
         System.out.println("--Mainend--");
     }
     
  }