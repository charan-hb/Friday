class Demo
 {
    static int area()
      {
         int b=10;
         int h=10;
         int res=b*h;
         return res;
      }
}
class Parallelogram3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         int area=Area.area();
         System.out.println("area="+area);
         System.out.println("--Mainend--");
     }
     
  }