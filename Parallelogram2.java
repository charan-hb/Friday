class Demo
 {
     void area(int b,int h)
      {
         int area=b*h;
         System.out.println("area="+area);
      }
}
class Parallelogram2
{
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area(10,20);
         System.out.println("--Mainend--");
     }
     
  }