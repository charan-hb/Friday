class Demo
 {
     void area(int a)
      {
         int area=a*a;
         System.out.println("area="+area);
      }
}
class Square2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(5);
         System.out.println("--Mainend--");
     }
     
  }