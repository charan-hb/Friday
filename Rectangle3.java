class Demo
 {
    static int area()
      {
         int w=10;
         int h=10;
         int res=w*h;
         return res;
      }
}
class Rectangle3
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