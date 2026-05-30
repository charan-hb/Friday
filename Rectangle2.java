class Demo
 {
    static void area(int w,int h)
      {
         int area=w*h;
         System.out.println("area="+area);
      }
}
class Rectangle2 
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(15,20);
         System.out.println("--Mainend--");
     }
     
  }