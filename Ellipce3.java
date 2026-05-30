class Demo
 {
    static double area(int a,int b)
      {
         final double pi=3.142;
         double res=pi*b*a;
         return res;
         
      }
}
class Ellipce3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         double area=Area.area(4,6);
         System.out.println("area="+area);
         System.out.println("--Mainend--");
     }
     
  }