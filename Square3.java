class Demo
 {
     int area()
      {
         int a=5;
         
         int res=a*a;
         return res;
      }
}
class Square3
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         int res=Area.area();
         System.out.println("area="+res);
         System.out.println("--Mainend--");
     }
     
  }