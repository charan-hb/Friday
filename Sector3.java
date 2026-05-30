class Demo
 {
    static int area(int r,int theta)
      {
         int res=theta*r*r;
         return res;
         
      }
}
class Sector3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         int area=Area.area(5,60);
         System.out.println("area="+area);
         System.out.println("--Mainend--");
     }
     
  }