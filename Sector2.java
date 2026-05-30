class Demo
 {
    static void area(int r,int theta)
      {
         int area=theta*r*r;
         System.out.println("area="+area);
      }
}
class Sector2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(5,60);
         System.out.println("--Mainend--");
     }
     
  }